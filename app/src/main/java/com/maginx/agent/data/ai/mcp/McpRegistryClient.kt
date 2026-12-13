package com.maginx.agent.data.ai.mcp

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.JsonPrimitive
import okhttp3.HttpUrl.Companion.toHttpUrlOrNull
import okhttp3.OkHttpClient
import okhttp3.Request
import java.io.IOException
import java.util.concurrent.TimeUnit

private const val MCP_REGISTRY_ENDPOINT = "https://registry.modelcontextprotocol.io/v0/servers"

/** A remote Registry result that is safe to show as a suggestion, not an installed/active connector. */
data class McpRegistryEntry(
    val name: String,
    val description: String,
    val endpoint: String,
    val transport: McpRegistryTransport,
    val version: String?,
) {
    /** Imports are deliberately disabled; the user must review settings and enable the server. */
    fun toDisabledConfig(): McpServerConfig = when (transport) {
        McpRegistryTransport.STREAMABLE_HTTP -> McpServerConfig.StreamableHTTPServer(
            commonOptions = McpCommonOptions(enable = false, name = name),
            url = endpoint,
        )
        McpRegistryTransport.SSE -> McpServerConfig.SseTransportServer(
            commonOptions = McpCommonOptions(enable = false, name = name),
            url = endpoint,
        )
    }
}

enum class McpRegistryTransport { STREAMABLE_HTTP, SSE }

/** Search the official MCP Registry. Parsing is pure/testable; network I/O stays off the main thread. */
class McpRegistryClient(
    private val httpClient: OkHttpClient = OkHttpClient.Builder()
        // Do not follow Registry redirects: a redirect must not silently change the reviewed origin.
        .followRedirects(false)
        .followSslRedirects(false)
        .connectTimeout(10, TimeUnit.SECONDS)
        .readTimeout(15, TimeUnit.SECONDS)
        .callTimeout(20, TimeUnit.SECONDS)
        .build(),
) {
    private val json = Json { ignoreUnknownKeys = true }

    suspend fun search(query: String, limit: Int = 20): List<McpRegistryEntry> = withContext(Dispatchers.IO) {
        val url = MCP_REGISTRY_ENDPOINT.toHttpUrlOrNull()!!.newBuilder()
            .addQueryParameter("version", "latest")
            .addQueryParameter("limit", limit.coerceIn(1, 50).toString())
            .apply { query.trim().takeIf(String::isNotEmpty)?.let { addQueryParameter("search", it.take(120)) } }
            .build()
        val request = Request.Builder().url(url).header("Accept", "application/json").get().build()
        httpClient.newCall(request).execute().use { response ->
            if (!response.isSuccessful) throw IOException("Registry search failed (HTTP ${response.code})")
            val body = response.body.string()
            if (body.length > 2_000_000) throw IOException("Registry response is too large")
            parse(body)
        }
    }

    internal fun parse(body: String): List<McpRegistryEntry> {
        val root = runCatching { json.parseToJsonElement(body).jsonObject }.getOrNull() ?: return emptyList()
        val servers = root.arrayOrEmpty("servers")
        return servers.mapNotNull { item ->
            val wrapper = item as? JsonObject ?: return@mapNotNull null
            val server = wrapper.objectOrNull("server") ?: return@mapNotNull null
            val status = wrapper.objectOrNull("_meta")
                ?.objectOrNull("io.modelcontextprotocol.registry/official")
                ?.string("status")
            if (status != null && status != "active") return@mapNotNull null
            val name = server.string("name")?.trim()?.takeIf { it.isNotEmpty() } ?: return@mapNotNull null
            val remotes = server.arrayOrEmpty("remotes")
            remotes.mapNotNull { remoteElement ->
                val remote = remoteElement as? JsonObject ?: return@mapNotNull null
                val transport = when (remote.string("type")?.lowercase()) {
                    "streamable-http", "streamable_http" -> McpRegistryTransport.STREAMABLE_HTTP
                    "sse", "http+sse" -> McpRegistryTransport.SSE
                    else -> null
                } ?: return@mapNotNull null
                val endpoint = remote.string("url")?.let(::validatedPublicHttpsUrl) ?: return@mapNotNull null
                McpRegistryEntry(
                    name = name.take(160),
                    description = server.string("description").orEmpty().trim().take(1200),
                    endpoint = endpoint,
                    transport = transport,
                    version = server.string("version")?.take(80),
                )
            }
        }.flatten().distinctBy { it.endpoint.trimEnd('/') }.take(50)
    }
}

/** Catalog entries must be HTTPS URLs; obvious local hosts and IP literals remain manual-only. */
internal fun validatedPublicHttpsUrl(value: String): String? {
    val url = value.toHttpUrlOrNull() ?: return null
    if (url.scheme != "https" || url.username.isNotEmpty() || url.password.isNotEmpty()) return null
    val host = url.host.lowercase().trimEnd('.')
    if (host == "localhost" || host.endsWith(".localhost") || host.endsWith(".local") ||
        host.endsWith(".internal") || host.endsWith(".test") || host.endsWith(".invalid") ||
        host.matches(Regex("[0-9.]+")) || ':' in host || '.' !in host
    ) return null
    return url.newBuilder().fragment(null).build().toString()
}

private fun JsonObject.objectOrNull(key: String): JsonObject? = this[key] as? JsonObject
private fun JsonObject.string(key: String): String? = (this[key] as? JsonPrimitive)?.contentOrNull
private fun JsonObject.arrayOrEmpty(key: String): JsonArray =
    (this[key] as? JsonArray) ?: JsonArray(emptyList())

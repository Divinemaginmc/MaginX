package com.maginx.agent.data.ai.mcp

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class McpRegistryClientTest {
    private val client = McpRegistryClient()

    @Test
    fun `parses active remote entries and imports disabled`() {
        val entries = client.parse(
            """{"servers":[{"server":{"name":"example/docs","description":"Docs","version":"1.2.0","remotes":[{"type":"streamable-http","url":"https://mcp.example.org/mcp"}]},"_meta":{"io.modelcontextprotocol.registry/official":{"status":"active"}}}]}"""
        )
        assertEquals(1, entries.size)
        val entry = entries.single()
        assertEquals("example/docs", entry.name)
        assertEquals(McpRegistryTransport.STREAMABLE_HTTP, entry.transport)
        val config = entry.toDisabledConfig() as McpServerConfig.StreamableHTTPServer
        assertFalse(config.commonOptions.enable)
        assertEquals("https://mcp.example.org/mcp", config.url)
    }

    @Test
    fun `accepts SSE but rejects inactive insecure local and malformed endpoints`() {
        val entries = client.parse(
            """{"servers":[
              {"server":{"name":"sse","remotes":[{"type":"sse","url":"https://sse.example.org/events"}]}},
              {"server":{"name":"inactive","remotes":[{"type":"streamable-http","url":"https://inactive.example.org/mcp"}]},"_meta":{"io.modelcontextprotocol.registry/official":{"status":"deprecated"}}},
              {"server":{"name":"http","remotes":[{"type":"streamable-http","url":"http://unsafe.example.org/mcp"}]}},
              {"server":{"name":"local","remotes":[{"type":"streamable-http","url":"https://127.0.0.1/mcp"}]}},
              {"server":{"name":"bad","remotes":[{"type":"stdio","url":"https://stdio.example.org"}]}}
            ]}"""
        )
        assertEquals(1, entries.size)
        assertEquals("sse", entries.single().name)
        assertEquals(McpRegistryTransport.SSE, entries.single().transport)
        assertFalse(entries.single().toDisabledConfig().commonOptions.enable)
    }

    @Test
    fun `deduplicates normalized endpoints and tolerates malformed response`() {
        val json = """{"servers":[
          {"server":{"name":"one","remotes":[{"type":"streamable-http","url":"https://mcp.example.org/path"}]}},
          {"server":{"name":"two","remotes":[{"type":"streamable-http","url":"https://mcp.example.org/path/"}]}}
        ]}"""
        assertEquals(1, client.parse(json).size)
        assertTrue(client.parse("not json").isEmpty())
    }

    @Test
    fun `url validator rejects credentialed and local urls`() {
        assertEquals(null, validatedPublicHttpsUrl("http://mcp.example.org/mcp"))
        assertEquals(null, validatedPublicHttpsUrl("https://user:pass@mcp.example.org/mcp"))
        assertEquals(null, validatedPublicHttpsUrl("https://server.local/mcp"))
        assertEquals("https://mcp.example.org/mcp", validatedPublicHttpsUrl("https://mcp.example.org/mcp#section"))
    }
}

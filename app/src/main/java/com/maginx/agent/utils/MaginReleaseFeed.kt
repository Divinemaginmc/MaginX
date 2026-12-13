package com.maginx.agent.utils

private const val RELEASES = "https://github.com/Divinemaginmc/MaginX/releases"
private const val RELEASE_API = "https://api.github.com/repos/Divinemaginmc/MaginX/releases"
private val stableTag = Regex("[vV]?[0-9]{1,8}([.][0-9]{1,8}){2}([+][0-9A-Za-z.-]+)?")
private val safeName = Regex("[A-Za-z0-9][A-Za-z0-9._+-]{0,175}[.]apk", RegexOption.IGNORE_CASE)

/** Rolling tags describe separate app IDs, NOT semantic versions. */
internal enum class MaginReleaseFeed(val rollingTag: String?) {
    Performance("maginx-perf-test"), Debug("debug-apk"), Stable(null);

    val endpoint: String
        get() = rollingTag?.let { "$RELEASE_API/tags/$it" } ?: "$RELEASE_API?per_page=30"

    val page: String
        get() = rollingTag?.let { "$RELEASES/tag/$it" } ?: RELEASES

    fun version(tag: String, draft: Boolean, prerelease: Boolean): String? {
        if (draft) return null
        if (rollingTag != null) return tag.takeIf { it == rollingTag }
        if (prerelease || !stableTag.matches(tag)) return null
        return tag.removePrefix("v").removePrefix("V").substringBefore('+')
    }

    fun accepts(tag: String, name: String, url: String, abis: List<String>): Boolean {
        if (version(tag, false, false) == null || !safeName.matches(name) || ".." in name) return false
        if (url != "$RELEASES/download/$tag/$name") return false
        val file = name.lowercase()
        if ("unsigned" in file) return false
        val arm = "arm64-v8a" in file || "arm64" in file
        val intel = "x86_64" in file
        if (arm && "arm64-v8a" !in abis || intel && "x86_64" !in abis) return false
        if ("armeabi" in file || ("x86" in file && !intel)) return false
        return when (this) {
            Performance -> file == "maginx-performance-arm64-v8a.apk"
            Debug -> file.startsWith("app-github-") && file.endsWith("-debug.apk")
            Stable -> (file.startsWith("maginx") || file.startsWith("app-github-")) &&
                listOf("debug", "perf", "test", "nightly").none { it in file }
        }
    }

    companion object {
        fun forBuild(buildType: String, play: Boolean): MaginReleaseFeed? {
            if (play) return null
            return when (buildType) {
                "perf" -> Performance
                "debug" -> Debug
                "release" -> Stable
                else -> null
            }
        }
    }
}

internal enum class ReleaseIssue { Limited, Denied, Unavailable }
internal class ReleaseFailure(val reason: ReleaseIssue) : java.io.IOException(reason.name)

internal fun releaseIssue(status: Int, remaining: String?, retryAfter: String?): ReleaseIssue = when {
    status == 429 || status == 403 && (remaining == "0" || !retryAfter.isNullOrBlank()) -> ReleaseIssue.Limited
    status == 401 || status == 403 -> ReleaseIssue.Denied
    else -> ReleaseIssue.Unavailable
}

internal fun releaseWaitSeconds(retryAfter: String?, reset: String?, now: Long): Long {
    val backoff = retryAfter?.toLongOrNull()?.takeIf { it > 0 }
    val quota = reset?.toLongOrNull()?.takeIf { it > now }?.minus(now)
    return (backoff ?: quota ?: 60L).coerceIn(1L, 86_400L)
}

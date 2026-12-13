package com.maginx.agent.utils

class MaginReleaseFeedTest {
    private val perf = MaginReleaseFeed.Performance
    private val debug = MaginReleaseFeed.Debug
    private val stable = MaginReleaseFeed.Stable
    private val apk = "MaginX-performance-arm64-v8a.apk"
    private val arm = listOf("arm64-v8a")
    private fun url(tag: String, file: String) = "https://github.com/Divinemaginmc/MaginX/releases/download/$tag/$file"

    @org.junit.Test
    fun respectsBuildVariant() {
        check(MaginReleaseFeed.forBuild("perf", false) == perf)
        check(MaginReleaseFeed.forBuild("release", false) == stable)
        check(MaginReleaseFeed.forBuild("debug", false) == debug)
        check(MaginReleaseFeed.forBuild("perf", true) == null)
        check(MaginReleaseFeed.forBuild("unknown", false) == null)
        check(perf.endpoint.endsWith("/tags/maginx-perf-test"))
        check(debug.endpoint.endsWith("/tags/debug-apk"))
        check(stable.endpoint.endsWith("releases?per_page=30"))
    }

    @org.junit.Test
    fun distinguishesRollingFromVersions() {
        check(perf.version("maginx-perf-test", false, true) == "maginx-perf-test")
        check(perf.version("debug-apk", false, false) == null)
        check(stable.version("continuous", false, false) == null)
        check(stable.version("debug-apk", false, false) == null)
        check(stable.version("v3.4.0+10", false, false) == "3.4.0")
        check(stable.version("v3.4.0", true, false) == null)
        check(stable.version("3.4.0", false, true) == null)
        check(stable.version("v3.4.0-rc1", false, false) == null)
    }

    @org.junit.Test
    fun restrictsAssets() {
        val tag = "maginx-perf-test"
        check(perf.accepts(tag, apk, url(tag, apk), arm))
        check(!perf.accepts(tag, apk, url(tag, apk), listOf("x86_64")))
        check(!perf.accepts(tag, apk, "https://example.org/$apk", arm))
        check(!perf.accepts(tag, apk, url("debug-apk", apk), arm))
        val testing = "app-github-arm64-v8a-debug.apk"
        check(debug.accepts("debug-apk", testing, url("debug-apk", testing), arm))
        check(!perf.accepts(tag, testing, url(tag, testing), arm))
        for (n in listOf("mapping.txt", "SHA256SUMS", "../app.apk", "MaginX-unsigned.apk", testing, apk)) {
            check(!stable.accepts("v3.5.0", n, url("v3.5.0", n), arm))
        }
        val prod = "MaginX-universal-release.apk"
        check(stable.accepts("v3.5.0", prod, url("v3.5.0", prod), arm))
    }

    @org.junit.Test
    fun classifiesFailuresAndRetryTimes() {
        check(releaseIssue(403, "41", null) == ReleaseIssue.Denied)
        check(releaseIssue(403, "0", null) == ReleaseIssue.Limited)
        check(releaseIssue(403, null, "90") == ReleaseIssue.Limited)
        check(releaseIssue(429, null, null) == ReleaseIssue.Limited)
        check(releaseIssue(503, null, null) == ReleaseIssue.Unavailable)
        check(releaseWaitSeconds("90", "144", 100L) == 90L)
        check(releaseWaitSeconds(null, "144", 100L) == 44L)
        check(releaseWaitSeconds(null, "1", 100L) == 60L)
    }
}

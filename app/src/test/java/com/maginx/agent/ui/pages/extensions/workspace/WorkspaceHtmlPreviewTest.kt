package com.maginx.agent.ui.pages.extensions.workspace

import org.junit.Assert.assertTrue
import org.junit.Test

class WorkspaceHtmlPreviewTest {
    @Test
    fun `inserts restrictive CSP immediately inside existing head`() {
        val result = restrictWorkspaceHtmlPreview("<html><head><title>Demo</title></head><body>ok</body></html>")
        assertTrue(result.indexOf("Content-Security-Policy") < result.indexOf("<title>"))
        assertTrue(result.contains("script-src 'none'"))
        assertTrue(result.contains("connect-src 'none'"))
        assertTrue(result.contains("default-src 'none'"))
    }

    @Test
    fun `creates head for HTML documents that omit it`() {
        val result = restrictWorkspaceHtmlPreview("<html><body>Hi</body></html>")
        assertTrue(result.contains("<html><head><meta http-equiv=\"Content-Security-Policy\""))
        assertTrue(result.contains("</head><body>Hi</body>"))
    }

    @Test
    fun `prepends CSP when HTML has no document wrapper`() {
        val result = restrictWorkspaceHtmlPreview("<p>plain fragment</p>")
        assertTrue(result.startsWith("<meta http-equiv=\"Content-Security-Policy\""))
        assertTrue(result.endsWith("<p>plain fragment</p>"))
    }
}

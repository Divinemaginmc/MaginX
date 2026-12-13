package com.maginx.agent.ui.pages.extensions.workspace

private const val PREVIEW_CSP = "default-src 'none'; img-src data: blob:; style-src 'unsafe-inline' data:; " +
    "script-src 'none'; font-src data:; connect-src 'none'; media-src data: blob:; " +
    "frame-src 'none'; object-src 'none'; base-uri 'none'; form-action 'none'"

/** Adds a restrictive policy to untrusted workspace HTML before loading it into the preview WebView. */
internal fun restrictWorkspaceHtmlPreview(html: String): String {
    val meta = "<meta http-equiv=\"Content-Security-Policy\" content=\"$PREVIEW_CSP\">"
    val headTag = Regex("<head(?:\\s[^>]*)?>", RegexOption.IGNORE_CASE).find(html)
    if (headTag != null) {
        return html.replaceRange(headTag.range.last + 1, headTag.range.last + 1, meta)
    }
    val htmlTag = Regex("<html(?:\\s[^>]*)?>", RegexOption.IGNORE_CASE).find(html)
    if (htmlTag != null) {
        val insertAt = htmlTag.range.last + 1
        return html.replaceRange(insertAt, insertAt, "<head>$meta</head>")
    }
    return "$meta$html"
}

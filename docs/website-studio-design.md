# Website Studio — V2 implementation design

## Decision and scope

Build a V2-native, workspace-backed Website Studio inspired by the original standalone MAGIN X workflow, without importing its runtime. V2's `WorkspaceRepository` and workspace tools already provide workspace-bound file read/write/edit and diff metadata; `MediaCreation` is for generated images/video, not chat-backed code projects. The observed gap is a cohesive web-project workflow: organize project files, inspect versions, and preview a website.

**Correction from source inspection:** V2 already has an HTML/HTM/SVG preview inside `WorkspaceFileEditorPage`, but it opens automatically for previewable files and uses the shared WebView wrapper, which enables JavaScript and doesn't apply a preview-specific navigation/network policy. Thus the actual first increment is to harden this existing preview: source view by default, user-triggered preview, restrictive CSP, scripts/network/navigation/file access disabled, and visible limitations. No parallel preview screen is needed.

No auto-publish, public links, GitHub writes, package installer, remote code execution, original project persistence format, or migration.

**Later increments, each separately reviewed:** chat-driven project dashboard/file grouping; per-chat version snapshots/restore; export through Android's user-selected document destination. These are not part of increment one.

## Existing interfaces and likely touchpoints

- Workspace access: `data/repository/WorkspaceRepository.kt` (`listFiles`, `readTextInRootfs`, workspace-bound APIs).
- Existing tool approvals/diffs: `data/ai/tools/WorkspaceTools.kt`; write/edit tools operate only in the assistant-bound workspace and return diff metadata. Current write/edit defaults are configurable; Studio must not weaken them.
- Workspace file UX: `ui/pages/extensions/workspace/WorkspacePage.kt`, `WorkspaceFileEditorPage.kt`, `WorkspaceFileType.kt`, and `WorkspaceVM.kt`.
- WebView/HTML preview candidates to inspect before implementation: `ui/pages/setting` and workspace components; do not reuse a generic browser with its normal external-navigation behavior without a security review.
- Original behavior reference only: original snapshot `74b1d6fe9215c6e88287a7015c2b1ab0d4411f0b`, `ai/Studio.kt`, `WebsiteFiles.kt`, `WebsiteCompletion.kt`, `WebsiteBrief.kt`, `Artifacts.kt`, and `ui/StudioUi.kt`. Do not copy source until the original repository license and each dependency/asset is reviewed. Reimplement only required behavior against V2 APIs.

## Increment 1: harden existing HTML preview

### Current behavior and changes
1. `WorkspaceFileEditorPage` already identifies `.html`, `.htm` and `.svg`; its preview currently opens by default for these files.
2. Change the default to source mode; preview requires the user's explicit tap. Keep the source/preview toggle.
3. Show an untrusted-preview notice while preview is active.
4. Replace the shared WebView wrapper for this preview only. The wrapper defaults JavaScript on, so it is unsuitable for untrusted workspace HTML. The dedicated Android WebView has no JavaScript bridge, JavaScript/DOM storage disabled, no file/content access, no downloads, no external navigation, no mixed content and no arbitrary intent handling.
5. Disable all network loads and network images. Deny navigation; inject restrictive CSP into HTML. This first preview intentionally does not resolve local project resources, so relative assets remain unavailable and no custom file-serving resolver is needed. If resource support is requested later, resolve canonical paths under the selected workspace and reject traversal/symlink escapes.
6. Do not send preview HTML to a remote service. Preserve the source editor if preview fails.


### Security and resource limits
- The existing workspace editor can preview content from local and remote workspace backends; this renderer displays supplied content only and has no file-resource resolver. Do not navigate to `http(s)://` pages.
- HTML/SVG are untrusted content. JavaScript and DOM storage stay disabled. No JavaScript interface objects are registered.
- No local subresources are resolved in this increment. Deny navigation to all destinations, including `file://`, `content://`, `javascript:`, `data:` and remote origins.
- Existing workspace read size limits remain in force. There is no resource traversal or recursive asset loading.
- Clean up WebView, callbacks, temporary resources and any file handles on exit. Never delete user workspace files as preview cleanup.

## Implementation sequence

1. **Complete:** inspect workspace file navigation, storage backends, canonical path handling, HTML detection and WebView settings. `WorkspaceFileSystem.resolvePath` canonicalizes paths and rejects paths escaping its root; workspace `readTextForPreview` supports local/remote content with size limits. The shared WebView wrapper enables JavaScript and has no per-preview navigation policy.
2. **Hardening implementation (in progress):** switch HTML/SVG editor to source-first; replace generic WebView use with a dedicated WebView, script/storage/file access disabled, all network/navigation denied, CSP injected into HTML, and an untrusted-preview notice. Add focused tests for CSP injection.
3. **Later, only if local assets are required:** implement a resolver-backed resource interceptor with canonical containment, symlink checks and file-size limits before allowing relative resources.
4. **Verification:** compile and run focused tests; then inspect WebView requests/navigation and lifecycle behavior. No APK until explicitly requested.
5. **Review and checkpoint:** document behavior/limitations, update the feature map, then review before project dashboard, history, restore or export work.

## Deferred increments

- **Chat-backed project artifacts:** key project data by V2 conversation/workspace IDs (never model/user-provided path names); version snapshots need bounded size/count, diff/restore rules and conflict behavior when workspace files changed outside the chat.
- **Export:** use Android Storage Access Framework; explicit user-selected destination and confirmation, no silent copies into shared storage.
- **Publishing/GitHub:** separate opt-in feature; use V2 auth, least-privilege scope, previewed diff, explicit per-write confirmation, rollback and clear deployment status. Not planned until user asks.

## Tests and acceptance criteria

- Workspace file reads remain constrained by existing workspace canonical path resolution and size checks.
- HTML/SVG preview is explicitly user-triggered from source mode; no implicit external URL loading.
- JavaScript is off by default; no JS bridge, DOM-to-native bridge, local file access or content access.
- Remote subresources/navigation and downloads are denied by default; UI explains limitations.
- Preview never changes workspace contents and cleanup never deletes user files.
- Selection/cancellation/rotation/back navigation release WebView resources without leaks or crashes.
- Editor remains unchanged and usable if preview is unsupported or fails.
- Tests and checks remain enabled; no signing/package/backend/user-data changes; no APK build unless requested.

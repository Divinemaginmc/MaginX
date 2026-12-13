# MAGIN X foundation + V2 capability layer

## Product decision

Use the original standalone MAGIN X (`maginx/` in `Divinemaginmc/Absolution-`) as the product foundation: MAGIN X name, glowing-X identity, core behavior, and carefully selected original MAGIN X features. Layer the current MAGIN X V2 application and its stronger implementation infrastructure on top. This is a product/capability integration, **not** a repository or APK merge.

Keep the V2 application shell, package identity, signing configuration, local databases, and Magin ID/Google authentication stable. Do not switch to Absolution's package ID, Firebase account/data flow, visual identity, or release-signing identity. Do not import the original app's personal memory/knowledge packs or private third-party material. Reuse code only after dependency, license, privacy, and device-performance review.

## Layer boundaries

1. **MAGIN X product core (original foundation):** permanent core identity, safety/truth/privacy priorities, selectable Mentor / PSYCHOROAST / Learning / Coder / Storyteller / Creative Director modes, and coherent response behavior. Store no core identity in deletable user memory.
2. **V2 application and data layer:** existing Compose chat/settings, user data stores, Magin ID + Google, account/session handling, and existing user configuration remain authoritative.
3. **V2 capability layer:** existing provider abstractions, memory and context pipeline, local tools, workspace/Codex agent, MCP/OAuth clients, and performance optimizations. MAGIN X's original persona/prompt layer should call into these capabilities; it must not claim they ran when they did not.
4. **Brand/assets:** keep the V2 glowing-X branding. Adopt original MAGIN X assets only when ownership/license and provenance are clear; exclude Absolution/other app branding and user/third-party personal material.

## Incremental integration order

- **Foundation (started):** inject the permanent MAGIN X core on each chat request; offer optional per-assistant personas with preferred temperatures; keep explicit user temperature settings; test prompt order, correction behavior, and vulnerable-user humor suppression.
- **Capability map:** compare the original inventory's MCP, GitHub/research, coding workspace, vision, voice, and creative tools against V2 implementations. Mark each `already covered`, `candidate`, or `not safe/portable`; do not duplicate tools that already work in V2.
- **MCP/connectors (audit complete; discovery is the production gap):**

  | Original MAGIN X (`maginx/`) | MAGIN X V2 checkout | Decision |
  |---|---|---|
  | `McpClient`: blocking JSON-RPC with Streamable HTTP and legacy HTTP+SSE fallback, paginated tool listing, metadata/annotations | Kotlin MCP SDK, Ktor SSE, per-server `McpSessionRegistry`, reconnect/sync lifecycle | Keep V2 transport/session implementation; do not transplant the blocking client. |
  | `McpAuth`: OAuth 2.1/PKCE discovery, dynamic registration, token refresh and persisted pending state | `McpOAuthCoordinator` + `McpOAuthDiscoveryClient`, loopback callback, Custom Tabs, refresh locking | Keep V2's auth/session and secret-storage path; add parity tests only for a demonstrated protocol gap. |
  | `Catalog` + `PluginHost`: starter/native plugin packs, featured remote servers, official Registry search, repo attach and plugin controls | V2 supports explicit server setup/import, assistant-level selection, per-tool enable/approval; no browsable connector catalog found in Settings | Port the **discovery/catalog UX**, not the original runtime. Registry results must be preview-only until the user explicitly adds them; add new servers disabled, show provenance/endpoint/transport, and never install code from a catalog. |
  | Native `filesystem`, memory, GitHub, fetch and developer tools | V2 already has workspace/filesystem, memory, GitHub, local tools and MCP tools | Map each native capability to its V2 counterpart; implement only missing behavior, not duplicate tools. |

  **First production slice:** add an official MCP Registry browser to V2 Settings using the existing V2 config, validation, OAuth and session APIs. Search/list/preview is read-only; adding a result requires explicit confirmation and starts disabled until the user configures/enables it. Unit tests should cover malformed registry results, HTTPS/host validation, supported remote transports, duplicate endpoints, and disabled-by-default imports. Do not use original plugin manifests, installers, token files or private callback scheme.
- **Coding/creative tools:** selectively adapt Codex/workspace and website-studio behavior behind existing V2 workspace and tool interfaces. Preserve plan/review/approval boundaries and prevent untrusted workspace content from being treated as instructions.
- **Media/voice/assets:** add only useful, license-cleared assets and capabilities, lazy-loaded where appropriate. Measure APK size, memory, startup, and chat-frame costs before enabling heavy models or media by default.

Each item is a separate reviewable change with focused unit tests and a recorded source/license. Preserve local data and current signing. Never replace the application ID or production signing key as part of feature integration. No APK build is implied by this plan.

## Current checkpoint

The assistant personality work in `MaginXPersonality.kt` implements the foundation/core and mode layer, with integration in `ChatRequestFactory` and an assistant-settings selector. The V2 provider, memory, tool, MCP, OAuth, workspace, and branding code remain in place. The original reference inventory is pinned at [`MAGIN_X_FILE_LIST.md`](https://github.com/Divinemaginmc/Absolution-/blob/ed60205/deliverables/MAGIN_X_FILE_LIST.md); it describes a source snapshot, not a release dependency closure. Tests and APK builds must be run once a JDK/build environment is available and only when requested.

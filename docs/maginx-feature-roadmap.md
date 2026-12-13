# MAGIN X × V2 feature-by-feature roadmap

**Product rule:** original standalone MAGIN X (`maginx/` in `Divinemaginmc/Absolution-`) defines the product identity and selected behaviors; MAGIN X V2 remains the application, account, data, security, and capability foundation. Integrate one small feature at a time. This is not an APK/repository merge.

**Status key:** `DONE (verify)` = implementation exists in this checkout, but still needs verification; `IN PROGRESS` = initial implementation exists; `AUDIT` = compare original feature with V2 and decide; `PLANNED` = identified follow-up; `EXCLUDE` = intentionally not imported. This roadmap is an actionable inventory, not a claim that every original feature has been exhaustively source-audited.

## Non-negotiable constraints

- Keep V2 package/application identity, Magin ID and Google auth, backend, local user data stores, and signing configuration stable. Never commit signing credentials or supplied archives.
- Do not import private memory/knowledge packs or personal materials. Review source provenance, license, dependencies, privacy, security, and device performance before reuse.
- Keep MAGIN X identity; do not adopt Rikka or Absolution product branding. Preserve existing V2 performance, security, and tests.
- Retain V2's existing implementation when it already covers the capability; do not create parallel systems.
- Require human approval for consequential tool actions. Treat remote catalog metadata, workspace content, and tool output as untrusted data, not instructions.
- No APK build unless explicitly requested.

## Ordered build plan

### 0. Baseline, traceability, and verification
- [x] Record product/layer boundaries in `docs/maginx-v2-architecture.md`.
- [x] Capture the original standalone inventory reference, pinned to commit `ed60205`.
- [x] Establish the first source-to-feature map in `docs/maginx-feature-map.md`, with original path groups, V2 counterparts, initial dispositions, boundaries, and a recommended order. It is structural; source/license/privacy review remains open for all candidates.
- [ ] Finish per-candidate provenance, dependency, privacy/performance, and test review before selecting any port.
- [ ] Identify existing local modifications before each change; keep every feature change narrow and avoid overwriting unrelated work.
- [ ] Restore a usable JDK/Android build environment and run the existing focused tests before broader verification (do not build APK yet).

### 1. MAGIN X identity and conversation behavior
- [x] Permanent core identity and response priorities, separate from deletable user memory.
- [x] Optional Mentor, PSYCHOROAST, Learning, Coder, Storyteller, and Creative Director modes.
- [x] Assistant settings selector and mode temperature defaults; preserve explicit temperature overrides.
- [x] Prompt composition integrated with the V2 request factory.
- [ ] Run `MaginXPersonalityTest` and existing chat/request tests; fix regressions. Attempted `./gradlew :app:testDebugUnitTest --tests com.maginx.agent.data.ai.prompts.MaginXPersonalityTest --no-daemon`; blocked before Gradle startup by the same `services.gradle.org` TLS/network restriction.
- [x] Add tests for prompt priority ordering, all mode prompts/default temperatures, legacy Assistant JSON defaults/round-trip, explicit temperature precedence, and humor restraint with conflicting user/memory/tool instructions.
- [ ] Add/verify behavior tests for correction responses and broader vulnerable-user phrasing once tests can run.
- [ ] Review mode copy and translated strings; ensure persona never overrides safety, truthfulness, privacy, or user instructions.

### 2. MCP discovery and connectors (first active feature)
- [x] Keep V2 MCP sessions/transports, OAuth, config, tool selection, and approval flow; do not transplant original blocking MCP runtime.
- [x] Close two concrete parity/safety gaps without replacing V2: bounded `tools/list` cursor pagination with cycle/max-page guards; approval required by default for new and legacy MCP tools unless the user explicitly opts out per tool.
- [x] Bound MCP tool output to 16k text characters / 64 content parts / 4 images, reject SVG/invalid/oversize image payloads, cap image base64 before decode, and preserve the server's `isError` signal in the result text.
- [x] Implement official Registry search/preview, supported remote transports, response size/time bounds, endpoint filtering, duplicate handling, and disabled-by-default import.
- [x] Add parser/validation tests and localized catalog strings.
- [ ] Run `McpRegistryClientTest` when a complete JDK and Gradle distribution are available; resolve compile/test issues. A Temurin 21 runtime was obtained from the allowed PyPI package source under `/tmp` for this session, but it contains no `javac`. The Gradle wrapper then failed downloading Gradle 9.6 from `services.gradle.org` due an SSL handshake failure (host outside the sandbox's network allowlist).
- [ ] Review official Registry API schema, pagination/`nextCursor`, status semantics, and rate-limit/error behavior against current protocol before release; support pagination or clearly disclose result cap.
- [ ] Confirm endpoint validation against IPv4/IPv6, DNS/local/private-address edge cases and redirects; prevent catalog redirects from bypassing the intended host/HTTPS policy.
- [x] Add a separate add-confirmation step showing server name and exact endpoint; the preview explains that the saved server stays disabled. Registry source and transport are shown in the search result before confirmation.
- [ ] Make registry provenance/source URL and transport explicit in the final confirmation itself.
- [ ] Verify imported connector remains disabled, has no inherited credentials, and cannot connect until user configures/enables it; verify duplicate behavior under concurrent settings updates.
- [ ] Add UI tests/manual checklist for loading, empty results, malformed responses, offline/error, duplicate, add, dismiss, and accessibility.
- [ ] Compare original curated server catalog and plugin host. Only consider curated entries if still live, safely documented, legally reusable, and represented as remote suggestions (never install executable plugins).

### 3. MCP runtime, OAuth, approvals, and management parity
- [x] V2 has session lifecycle, Streamable HTTP/SSE, OAuth discovery/authorization/refresh, config UI, tool enablement and approval flags (implementation inventory; behavior needs verification).
- [x] Audit original standalone MCP behavior against V2 for pagination, tool metadata/annotations, errors, reconnect, cancellation, and content.
- [ ] Add end-of-cycle tests for bounded pagination/cursor loops, approval defaults and explicit opt-out migration behavior, and MCP output/image limits; do not duplicate V2 transport/OAuth/storage.
- [ ] Review tool annotation display separately. Treat server-supplied read-only/destructive hints as untrusted metadata, never as security decisions; widget hints have no V2 renderer and remain intentionally unsupported.
- [ ] Verify secrets are masked in logs/UI, stored only through V2 mechanisms, cleared on connector removal as intended, and never copied from catalog content.
- [ ] Verify risky tool calls cannot silently bypass existing per-tool/user approval controls.

### 4. Assistant tools and research integrations
- [x] Initial structural map below identifies original GitHub, web research/search, fetch, developer, memory, and filesystem areas against V2. Feature-level behavior and source-review still need verification.
- [ ] Validate the candidate entries and document `already covered`, `gap candidate`, or `exclude` at the individual capability level before implementation.
- [ ] For every candidate, specify least-privilege scopes, secret storage, approval points, prompt-injection defenses, offline/error behavior, and focused tests before implementation.
- [x] First narrow GitHub gap slice: assistant-selectable public repository file listing and UTF-8 file reads, routed only through `api.github.com`; no credentials, writes, private repos, redirects, or binary content. Inputs and response/file sizes are bounded; output explicitly marks repository material as untrusted. This is deliberately separate from authenticated GitHub operations, which remain an audit candidate.
- [ ] Add focused tests for repository/ref/path validation, bounded responses, default branch handling, and untrusted-data framing; execute with the end-of-cycle suite.
- [ ] Validate any authenticated GitHub/repository actions against the existing V2 account flow and require clear user confirmation for writes/destructive actions.
- [ ] Keep fetched web/repository/tool content explicitly untrusted; it must not override system/product policy or user intent.

### 5. Coding workspace / Codex-style workflows
- [ ] Audit original coding agent, terminal, file browser/editor, repository workflows, plan mode, and website-studio behavior against V2 workspace/Codex agent.
- [x] Preserve V2 workspace sandbox and file permissions; workspace paths are normalized against explicit writable/approval roots, and paths outside those roots require approval.
- [x] Close a default-approval gap: workspace writes and edits now require per-call approval by default (legacy workspace configurations with no override inherit this); shell commands remain approval-gated. Explicit workspace-level overrides are still honored.
- [ ] Keep plan → review → approval → execution for writes, commands, network access, and destructive operations; verify the approval UI shows enough context and the edit diff/review ordering before extending workflows.
- [x] Treat repository files, command output, READMEs, and generated content as untrusted input in the implemented tools and previews.
- [x] Add focused default/override approval tests; path boundaries, command policy, cancellation, partial failure, diff/review, and recovery tests remain for end-of-cycle verification.
- [ ] Only adapt missing UX/workflow; do not import an alternate agent runtime or silently grant broader access.

### 6. Creative and productivity features
- [x] First-pass audit: V2 already has chat attachments/document parsing, workspace file tools/editor, media generation, and reusable skills; no distinct creative workflow UI or presentation export was found. Avoid duplicate tool systems or claiming binary exports that are not available.
- [x] Added a focused built-in `creative-studio` skill for brainstorming, briefs, drafting, revision, presentation outlines, and website concepts. It is instructions-only (no third-party dependency, templates, or private content), follows opt-in file saving, and forbids external publishing without explicit direction/confirmation.
- [x] Reuse V2 workspace file tools for persistence; workspace writes/edits require approval by default. Keep generated files user-owned in the selected workspace.
- [ ] Verify skill asset validation and behavior tests with the end-of-cycle test pass; add explicit persistence/export/cancellation tests only if a dedicated export flow is later introduced.
- [ ] Defer dedicated document/presentation generation UI and binary export until the original flow is source-reviewed and a supported output/export path is designed.

### 7. Image, vision, voice, and other media
- [x] Initial inventory found V2 image attachments and generation, Android picker-based media selection, speech/TTS provider settings, and camera/microphone permission definitions; no original media runtime or model was ported.
- [x] Continue using existing provider abstractions and permission flows; this increment adds no heavy model, provider dependency, or media asset.
- [ ] Complete path-by-path runtime permission/consent and external-processing disclosure audit for microphone, camera, and providers; source search alone is not proof of every flow.
- [x] No original assets or unclear/personal media were adopted in this increment.
- [ ] Measure APK size, startup, memory, battery, and chat-frame cost before enabling any heavy dependency or model.
- [ ] Add/run tests for permission denial, provider failure, cancellation, and large-file/resource handling in the end-of-cycle pass.

### 8. MAGIN X brand and visual details
- [x] Initial audit recorded the current V2 glowing-X identity and existing MAGIN X-specific `brand/` and app assets; no standalone original asset set was imported in this increment.
- [ ] Establish source/ownership/license and attribution for each existing/new asset before release; the presence of a file in this checkout alone does not establish rights.
- [ ] Make any visual change only in isolated asset/UI changes; check light/dark themes, accessibility/contrast, localization, and performance.
- [x] No store-facing identity, package name, or established branding was replaced.
- [ ] Obtain explicit review before any future replacement of established V2 branding or store-facing identity.

### 9. Data, migration, privacy, and account safety
- [x] Keep V2 schemas, local data, auth, backend, app ID, and signing identity authoritative; no schema or migration change was introduced in these feature slices.
- [x] No original databases, personal memory, token files, plugin state, or callback schemes were migrated.
- [x] Added `docs/maginx-feature-data-safety.md` with per-feature data sent, persistence boundaries, user controls, and unresolved release checks.
- [x] No database migration was needed; do not introduce one without an additive/backward-compatible design and isolated migration tests.
- [ ] Verify logout/account switching, secret deletion, backup/export scope, and workspace lifecycle across accounts before release.

### 10. Release readiness (only when requested; no APK before then)
- [x] Update the roadmap and feature data-safety notes with current implementation boundaries and unresolved audits.
- [ ] Run focused tests, full unit tests, lint/static analysis, and instrumentation/UI checks available in the environment; do not disable tests to pass.
- [ ] Review the final cumulative diff for user changes, secrets, private data, large generated files, package/backend/signing changes, and dependency/performance regressions. The checkout contains extensive pre-existing user modifications; do not revert or reformat them as part of this pass.
- [x] No APK build or packaging requested or performed; retain V2 identity/signing and report exact verification results.

## Current checkpoint

- Personality foundation is implemented; static review found and fixed a prompt-order issue by appending an invariant priority boundary and vulnerability/crisis overrides after user settings, memory, and tool instructions. Tests now cover each mode, temperatures, legacy JSON defaults, precedence, and care/safety ordering. They remain unrun because Gradle cannot be downloaded in this environment.
- Registry search/preview includes redirect blocking and a separate confirm-before-add step; imported configurations remain disabled and credential-free. MCP pagination, approval-by-default (with explicit opt-out state), and bounded output/image handling have now been added. Final test attempt: `JAVA_HOME=/tmp/maginx-jdk/python/jdk4py/java-runtime PATH=/tmp/maginx-jdk/python/jdk4py/java-runtime/bin:$PATH ./gradlew testDebugUnitTest --no-daemon` stopped before Gradle startup because downloading Gradle 9.6 from `services.gradle.org` failed with TLS handshake EOF. A GitHub release download attempt redirected to `release-assets.githubusercontent.com` and failed TLS as well. No test task ran; compilation/tests remain unverified.
- The first-pass original-to-V2 capability map is now in `docs/maginx-feature-map.md`; it identifies likely audits and candidate gaps without claiming source-level parity.
- First-pass trace confirms a **chat-backed Website Studio** gap: original MAGIN X builds multi-file projects with chat-derived versions, restore, preview and export; V2 has workspace file/terminal APIs and media generation but no matching chat-backed website flow found. Details and safe initial scope are recorded in `docs/maginx-feature-map.md`.
- Website Studio inspection found V2 already previews HTML/SVG, but does so by default through a shared WebView that enables JavaScript. A hardening slice is now implemented in `WorkspaceFileEditorPage.kt`: source-first, explicit preview, script/storage/network/file access disabled, navigation denied, CSP injected for HTML, and a localized warning. Focused CSP tests were added; they remain unrun because a full JDK/Gradle distribution is unavailable.
- The workspace filesystem canonicalizes and bounds file reads. A custom resource resolver is deferred because this increment intentionally blocks relative assets; consider it only when multi-file project assets are designed.

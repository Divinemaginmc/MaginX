# Top AI capability roadmap for MaginX

This is a MaginX-native capability plan inspired by the GitHub projects discussed with the user. It is not a plan to copy those projects or replace V2's provider, account, workspace, signing, or approval infrastructure. Preserve all existing work in the active worktree.

## Scope and rollout

Implement focused features in this order. Add implementations first and run the relevant tests together at the end of the implementation batch. Do not build an APK unless explicitly requested. Do not add unauthenticated third-party routing without clear opt-in, endpoint provenance, privacy disclosure, and bounded failure behavior.

| # | Capability | MaginX implementation boundary | Status |
|---|---|---|---|
| 1 | Kilo AI Gateway and AI Horde providers | Reuse the existing OpenAI-compatible provider/configuration, live model listing, and provider settings. Kilo anonymous access is for eligible free models only; AI Horde anonymous access uses its documented zero key and has lowest queue priority. No claims of unlimited service. | Initial provider presets added; tests and live compatibility verification pending. |
| 2 | Local Ollama connection | Reuse custom OpenAI-compatible provider settings; make endpoint setup clear for Android devices. Do not assume `localhost` on a phone reaches a desktop, scan LAN devices, or disable Android network protections. | Audit/config UX pending. |
| 3 | Model routing and fallback | Add only if a safe gap exists; never silently route sensitive prompts to another company or a public free endpoint. Require explicit per-assistant opt-in and visible fallback state. | Not implemented; design/security review pending. |
| 4 | Agent task planning | Build on existing code mode and tool loop; require plan confirmation for consequential actions. | Existing capability audit pending; avoid duplicate agent runtime. |
| 5 | Workspace code edits | Build on existing diffs, allowed workspace roots, approval prompts, and shell lifecycle tools. | Existing capability audit pending. |
| 6 | GitHub repository workflows | Public repository listing/file-reading exists. Private access and writes require explicit scope/account review and user confirmation; no token scraping or silent PR/push. | Public read-only feature exists; authenticated workflow gap review pending. |
| 7 | MCP and skills catalog | Build on existing MCP/OAuth and skills UI; catalog entries remain suggestions, not executable installers. | Existing capability audit pending. |
| 8 | Document knowledge / RAG | Reuse existing memory and retrieval systems; define import, source display, deletion, and privacy behavior before adding document ingestion. | Existing capability audit pending. |
| 9 | Scheduled and messaging automations | Reuse Android scheduling/notification infrastructure where available; require explicit opt-in, least privilege, and a clear pause/stop control. | Audit pending. |
| 10 | Permissions and privacy controls | Keep per-tool approval and workspace boundaries; make provider disclosures/fallback destinations visible and preserve a user-controlled deny path. | Existing approval controls present; cross-feature audit pending. |

## First implementation slice: keyless-compatible providers

- Kilo Gateway base URL: `https://ai-gateway.kilo.ai/api/v1`; its model catalog is dynamic and anonymous access is limited to eligible free models. The app omits the Authorization header when the provider key is blank, while preserving configured custom headers.
- AI Horde OpenAI-compatible base URL: `https://oai.aihorde.net/v1`; the anonymous key is `0000000000`. Anonymous jobs can wait longer and can be restricted under load. Users may configure a personal key for improved priority.
- Both providers reuse existing provider/model settings and model discovery; no third-party model list or inference proxy is bundled.
- Do not send confidential data to public free routes. Verify current upstream model availability and behavior before release.

## Verification still required

Run the focused and full Android unit-test suites together after the implementation batch is complete, then verify compilation through the existing GitHub Actions workflows if local Gradle remains blocked. Tests must include blank-key request headers, AI Horde anonymous authorization, model-list parsing, and settings normalization/migration. Do not treat a static diff review as a substitute for compilation/tests.

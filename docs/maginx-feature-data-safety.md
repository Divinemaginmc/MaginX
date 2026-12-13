# MAGIN X feature integration: data-safety notes

Scope: data handling relevant to the feature increments in this roadmap. This is a source-level inventory, not a legal privacy notice or a complete audit of every provider/backend.

## Feature-by-feature handling

| Feature | Data used / sent | Local persistence and retention | User control / boundary |
|---|---|---|---|
| Personality modes | Mode instructions and conversation context are assembled into requests to the user's selected model provider. | Assistant configuration follows V2's existing local data and backup/export behavior; no new separate persona database or original-app memory pack was added. Conversation retention follows existing V2 conversation behavior. | User selects mode per assistant. It cannot override safety, truthfulness, or user intent. Provider-side retention is controlled by the selected provider, not this app feature. |
| MCP hardening/catalog | Connector endpoint, selected tool arguments/results, and OAuth authorization data are used to connect to configured servers. Registry search sends search text to the official Registry service. | Uses existing V2 config and OAuth persistence; no original token store or plugin state imported. Conversation tool calls/results remain subject to existing conversation retention. | Import requires explicit action and starts disabled. Per-tool approval is on by default, including legacy configurations without an explicit opt-out. Server output is untrusted. Verify secret deletion and masking behavior during release review. |
| Public GitHub repository reader | Sends owner/repository/ref/path requests to `api.github.com`; no GitHub credential is sent. Public file content is returned through the normal assistant tool/conversation pipeline. | No feature-specific repository cache or credentials are created. Tool results may be retained as part of the conversation under existing V2 behavior. | User enables the assistant tool. It is read-only, public-only, bounded, and rejects redirects. Treat all returned repository text and paths as untrusted. |
| Creative Studio skill | Instructions are packaged as a static built-in skill. If the user asks to save an output, generated text is written through V2 workspace tools. | Skill has no private template pack or script. Saved files remain in the user-selected workspace and follow that workspace's lifecycle and export/deletion behavior. | Skill does not write unless asked; workspace writes/edits require per-call approval by default. No publish/share/deploy action is included. |
| Image, voice, and media | Existing attachment, media-generation, speech and provider flows may send user-selected content or prompts to the configured provider. Camera/microphone functionality is permission-gated where invoked. | Existing V2 file, conversation, provider, and media handling applies; no new models or media assets were added in this feature pass. Exact provider retention varies. | Prefer Android picker contracts and runtime permissions; user chooses configured provider. Do not add background capture or broaden permissions. Permission-denial/cancellation and large-file paths still need end-of-cycle tests/manual checks. |

## Identity, account, and migration invariants

- V2 remains authoritative for application ID/package, Magin ID and Google authentication, backend, local databases, signing identity, user data, MCP config, and workspace state.
- No original MAGIN X database, personal memory/knowledge pack, auth token, plugin state, callback scheme, or signing material is migrated.
- The current feature increments add no database migration, account identifier, server-side storage, analytics event, or credential source. The public GitHub reader is intentionally unauthenticated.
- Assistant mode and local tool choices are ordinary assistant configuration and do not change account identity or authorize access beyond the existing V2 capability/approval controls.

## Open release checks

- Confirm exact storage/protection and removal semantics for provider credentials, MCP OAuth tokens, workspace SSH credentials, conversations, and generated files from the owning V2 modules; this document does not claim a complete account-switch/logout audit.
- Verify logout/account switching cannot expose prior-account conversations, MCP secrets, or workspace state; verify backup/export includes only intended data and deletion is effective.
- Check the final Android permission request paths and user-facing external-processing disclosures for each selected provider.
- Keep source/license provenance for any new visual/media assets; do not ship unclear or private source material.

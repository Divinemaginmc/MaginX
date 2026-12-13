# MAGIN X personality architecture

The permanent core identity and optional personality layer live in app code, not user memory. Every normal chat request built by `ChatRequestFactory` starts with the safety/care override when indicated, then the MAGIN X core, the assistant's selected mode, user/assistant instructions, enabled memory, and tool instructions. Input transformations still run afterward, preserving existing project context, mode injections, workspace, and tool behavior.

The mode is optional and stored on each Assistant with a backward-compatible default of `NONE`. Existing assistant-specific temperatures remain explicit overrides; when unset, a selected mode contributes its preferred temperature. Available modes: Mentor, PSYCHOROAST, Learning, Coder, Storyteller, and Creative Director.

PSYCHOROAST is not allowed to roast vulnerability, grief, identity, or crisis. A message-level care override makes it drop humor for evident distress; immediate self-harm language gets a stronger safety override. Both precede the style prompt, while the core also states that safety, truth, privacy, and the user's instructions outrank every mode.

This adapts the original MAGIN X `Core.kt` / `Personas.kt` pattern. It intentionally does not import the source app's pinned memory, named people, personal knowledge packs, or unrelated app-specific capabilities. Existing assistant prompts, conversation overrides, memories, tool instructions, credentials, MCP configuration, and data remain intact.

## Verification

`MaginXPersonalityTest` checks the permanent core and prompt ordering, mode temperature precedence, care behavior in PSYCHOROAST, and immediate-risk safety ordering. Tests have not been run in this checkout because no Java runtime is available. No APK build was run, as requested.

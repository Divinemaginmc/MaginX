<p align="center">
  <img src="brand/logo.png" width="160" height="160" alt="MaginX-Agent logo" />
</p>

# MaginX-Agent

**MaginX-Agent** is a fast, native Android AI agent built for people who bring their own endpoints and want real work done on a **4 GB RAM** phone. Most mobile chat apps trap you inside one vendor, drown simple tasks in subscription tiers, or turn into slow web wrappers the second a thread gets long. MaginX-Agent takes a sharper path: native Compose speed, bring-your-own endpoints, and focused modes that stay out of your way.

<p align="center">
  <img src="docs/img/chat.png" width="220" alt="Chat" />
  <img src="docs/img/assistants.png" width="220" alt="Assistants" />
  <img src="docs/img/models.png" width="220" alt="Models" />
</p>

## What Makes It Different

- **Your endpoints, your rules:** Connect OpenAI, Anthropic, or Gemini-compatible URLs and custom headers without vendor lock-in.
- **An agent, not just a chat box:** local tools, MCP servers, per-workspace sandboxes with a shell, phone-use, and web search are wired into the same conversation loop.
- **Native and fast:** pure Jetpack Compose, baseline-profiled, no WebView in the critical path — smooth on low-memory devices.
- **Modes instead of clutter:** switch between `story`, `companion`, `compare`, `playground`, and `code` prompts bundled in `app/src/main/assets/maginx/modes/`.
- **Small context on tight memory:** keep continuity with compact JSON notes (`story-bible.json` and `pinned-memory.json`) instead of pasting massive logs every turn.
- **Draft in chat, apply in Termux:** code mode pushes for a short plan, exact file paths, and a minimal unified diff so your repos stay intact.
- **MD3 Expressive UI:** Material 3 Expressive theming, expressive motion, morphing brand mark, and a brand splash on Android 12+.

## The Brand

The **Spark X** mark: a white arm crossed by a violet→cyan energy arm that bursts into a spark at its tip — the agent finishing its run. Every launcher asset (adaptive layers, legacy tiles, monochrome themed icon, web favicon) is generated from one master:

```
brand/src/*.svg        master vectors
brand/build_icons.py   rasterizer (python, pillow+numpy) -> app/src/main/res/mipmap-*/
```

## Module Map

| Module       | Role |
|--------------|------|
| `app`        | Main application module: UI, ViewModels, core logic |
| `ai`         | AI SDK abstraction layer (OpenAI, Google, Anthropic, ...) |
| `common`     | Shared utilities and extensions |
| `document`   | PDF / DOCX / PPTX / EPUB parsing |
| `material3`  | Material color utilities |
| `ui`         | Reusable Compose components |
| `search`     | Search SDK (Exa, Tavily, Zhipu, Bing, Brave, SearXNG, ...) |
| `speech`     | TTS / ASR |
| `web`        | Embedded Ktor server + static web client (built from `web-ui/`) |
| `workspace`  | Sandboxed per-workspace file system + shell for AI tools |
| `terminal`   | Termux `terminal-emulator` core (binary compatible) |
| `mediagen`   | Media generation providers |
| `oauth`      | OAuth flows for model accounts |

## Development

```bash
./gradlew assembleGithubDebug    # debug APK (GitHub channel)
./gradlew assembleGithubRelease  # release APK
./gradlew bundlePlayRelease      # Play AAB
./gradlew test                   # JVM unit tests
./gradlew lint                   # Android Lint
```

Debug builds run through GitHub Actions (`.github/workflows/debug-apk.yml`) with zero local compilation. The release pipeline builds a draft GitHub release — the in-app update checker reads the latest release from this repository.

> **Note:** release/daily builds inject `GOOGLE_SERVICES_JSON` from a repo secret; it must contain a Firebase client for `com.maginx.agent`.

## Project Status

MaginX-Agent is in early active build: locking down a green debug APK baseline first, then wiring the mode bar, pinned context files, sandboxed HTML/JSON previews, and 2-endpoint comparison one small commit at a time.

## License

MIT — see [LICENSE](LICENSE).

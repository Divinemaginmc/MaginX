# MaginX

**MaginX** is an open-source Android AI hub built for people who bring their own custom endpoints and want real work done on a **4 GB RAM** phone. Most mobile chat apps trap you inside one vendor, drown simple tasks in subscription tiers, or turn into slow web wrappers the second a thread gets long. MaginX aims for a sharper middle ground: native Android speed, bring-your-own endpoints, and focused modes that stay out of your way.

Instead of rebuilding networking, storage, and MCP plumbing from scratch, MaginX stands on **RikkaHub** and layers clean workflows on top. Stories, companion chat, side-by-side endpoint checks, offline previews, and coding drafts all live in one thread list instead of five half-finished apps.

## What Makes It Different

- **Your endpoints, your rules:** Connect OpenAI, Anthropic, or Gemini-compatible URLs and custom headers without vendor lock-in.
- **Modes instead of clutter:** Switch between `story`, `companion`, `compare`, `playground`, and `code` prompts bundled in `app/src/main/assets/maginx/modes/`.
- **Small context on tight memory:** Keep continuity with compact JSON notes (`story-bible.json` and `pinned-memory.json`) instead of pasting massive logs every turn.
- **Draft in chat, apply in Termux:** Code mode pushes for a short plan, exact file paths, and a minimal unified diff so your repos stay intact.
- **Cloud-compiled APKs:** Debug builds run through GitHub Actions (`.github/workflows/debug-apk.yml`) with zero local compilation.

## How It Fits the Magin Set

MaginX acts as the thinking and drafting desk. It validates **9:16** cut plans for **MaginCut**, summarizes short text notes from **MaginMemory**, and checks `theme.json` tweaks for **MaginPlay**—passing plain text instead of heavy background bridges.

## Project Status

MaginX is in early active build: locking down a green debug APK baseline first, then wiring the mode bar, pinned context files, sandboxed HTML/JSON previews, and 2-endpoint comparison one small commit at a time.

## License & Attribution

MaginX builds on **RikkaHub** and follows **AGPL-3.0** requirements. Keep `LICENSE`, copyright notices, and source availability intact.

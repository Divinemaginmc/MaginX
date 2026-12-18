# MaginX-Agent · Brand

## The mark — "Spark X"

A white arm crossed by a violet→cyan **energy arm** that bursts into a **spark** at its tip —
the agent finishing its run. The colour split at the crossing reads as depth, and the spark
is the memorable hook.

| File | Meaning |
|---|---|
| `src/background.svg` | Deep-space indigo field (diagonal base + violet glow + vignette) |
| `src/foreground.svg` | The mark on transparency (adaptive foreground layer) |
| `src/monochrome.svg` | Flat-white mark for Android themed icons |
| `src/legacy-tile.svg` | Full-bleed tile for pre-O launchers (mark at 72%) |
| `logo.png` | 512px squircle render, used in READMEs |
| `preview/` | Regenerated proofs: circular/squircle masks, themed monochrome, 48px legibility |

## Colours

| Token | Hex | Use |
|---|---|---|
| Indigo 900 | `#1E1B4B` | background base |
| Indigo 700 | `#312E81` | background base (edge) |
| Violet 500 | `#8B5CF6` | energy arm tail |
| Cyan 400 | `#22D3EE` | energy arm tip |
| Indigo primary (UI) | `#3F51D6` | default theme primary (light) |
| Indigo primary (UI) | `#C0CAFF` | default theme primary (dark) |
| Cyan tertiary (UI) | `#006A72` / `#4CDDE8` | default theme tertiary (light/dark) |

The in-app default theme is `MaginXTheme` (`id = "maginx"`, first preset,
`app/src/main/java/com/maginx/agent/ui/theme/presets/MaginXTheme.kt`).

## Regenerating launcher assets

```bash
python3 -m venv .venv-tools && .venv-tools/bin/pip install pillow numpy
.venv-tools/bin/python brand/build_icons.py
```

This rewrites:

- `app/src/main/res/mipmap-{mdpi,hdpi,xhdpi,xxhdpi,xxxhdpi}/ic_launcher*.png`
  (48dp legacy tile + 108dp adaptive background / foreground / monochrome layers)
- `app/src/main/res/drawable-{…}/ic_stat_maginx.png` (24dp notification small icons)
- `web-ui/public/favicon.ico` (16/24/32/48)
- `brand/preview/*.png`

Design changes: edit **both** the `src/*.svg` masters and the `GEOM` block in
`build_icons.py` — they intentionally share the same numbers.

## MX monogram — official premium mark (AURA)

The current official identity is the **MX monogram**: a geometrically balanced
interlocking M + X with a restrained violet→magenta gradient, an orbital energy
ring, and a small intelligence spark (lockups only). Palette follows the AURA
brand tokens (`#853CFF → #A855F7 → #E83CFF` on `#080610`, silver `#E8E4F4`).

| File | Meaning |
|---|---|
| `src/mx-app-icon.svg` | 1024² app icon master — rounded-square black, monogram + ring, no wordmark |
| `src/mx-primary.svg` | Horizontal lockup (monogram + **MaginX** wordmark), transparent |
| `src/mx-secondary.svg` | Vertical lockup, transparent |
| `src/mx-mono-white.svg` / `src/mx-mono-black.svg` | Single-color lockups, no gradients |
| `src/mx-foreground.svg` / `src/mx-background.svg` / `src/mx-monochrome.svg` | Android adaptive icon layers |
| `mx-app-icon-1024.png`, `mx-primary.png`, `mx-secondary.png`, `mx-mono-*.png` | Rendered deliverables |

The wordmark is custom geometric lettering: **Magin** in soft silver `#E8E4F4`,
**X** in the violet→magenta gradient. It must always spell `MaginX` exactly.

### Regenerating MX renders

```bash
npm install @resvg/resvg-js
node brand/render_mx.mjs   # rewrites res/mipmap-*/ic_launcher*, ic_stat_maginx, drawable/maginx_logo, brand/*.png
```

`build_icons.py` above still describes the legacy Spark X pipeline; the `mx-*`
masters are authoritative for the current identity.

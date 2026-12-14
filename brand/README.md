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
| MaginX blue (UI) | `#2457D6` | default theme primary (light) |
| Glacier blue (UI) | `#8AB4FF` | default theme primary (dark) |
| Cyan-blue secondary (UI) | `#286795` / `#7DCFFF` | default theme secondary (light/dark) |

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

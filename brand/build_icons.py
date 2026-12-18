#!/usr/bin/env python3
"""
Build every MaginX-Agent launcher asset from the master geometry.

The mark — "Spark X":
  - Arm A: pure white, full-length, top-left to bottom-right.
  - Arm B: violet→cyan gradient "energy arm", bottom-left to top-right, drawn OVER
    arm A. The colour split makes the crossing read as depth, not noise.
  - Spark: a white 4-point star bursting from arm B's tip — the agent finishing
    its run. It is the memorable hook.

The design lives in two places on purpose:
  brand/src/*.svg     — the human-readable master (what you edit)
  this file           — the rasterizer (same numbers, rendered at 4x supersampling)

They share one geometry block (GEOM below); change a value there and both stay true
to the design doc comments in the SVGs.

Outputs (app/src/main/res/mipmap-<dpi>/):
  ic_launcher.png              48dp  legacy full tile
  ic_launcher_background.png   108dp adaptive background layer
  ic_launcher_foreground.png   108dp adaptive foreground layer (alpha)
  ic_launcher_monochrome.png   108dp adaptive monochrome layer (alpha)

Plus:
  web-ui/public/favicon.ico    16/24/32/48
  brand/preview/*.png          visual proofs
"""

import pathlib

import numpy as np
from PIL import Image, ImageDraw

ROOT = pathlib.Path(__file__).resolve().parent.parent
SRC = ROOT / "brand" / "src"
RES = ROOT / "app" / "src" / "main" / "res"

# ----------------------------------------------------------------------------
# Geometry — 432px canvas (xxxhdpi 108dp layer). Identical to brand/src/*.svg.
# ----------------------------------------------------------------------------
C = 216.0                 # canvas center
ARM_HALF = 67.2           # arm endpoint offset from center (45deg) -> 148.8 / 283.2
ARM_R = 29.0              # arm half-width (stroke 58)
SPARK_CX, SPARK_CY = 288.1, 143.9
SPARK_R = 30.0
LEGACY_SCALE = 0.72       # mark scale inside the legacy full tile

ARM_A_TL = (C - ARM_HALF, C - ARM_HALF)     # white arm: top-left  -> bottom-right
ARM_A_BR = (C + ARM_HALF, C + ARM_HALF)
ARM_B_TR = (C + ARM_HALF, C - ARM_HALF)     # energy arm: top-right tip
ARM_B_BL = (C - ARM_HALF, C + ARM_HALF)     #                      bottom-left tail
SPARK_GRAD_TOP = (288.1, 117.9)
SPARK_GRAD_RIGHT = (314.1, 143.9)
SPARK_GRAD_BOTTOM = (288.1, 169.9)
SPARK_GRAD_LEFT = (262.1, 143.9)
SPARK_K1 = SPARK_R * 0.07
SPARK_K2 = SPARK_R * 0.30

COL_BG0 = (0x1A, 0x1F, 0x52)
COL_BG1 = (0x1E, 0x1B, 0x4B)
COL_BG2 = (0x31, 0x2E, 0x81)
COL_GLOW = (0x8B, 0x7C, 0xFF)
COL_GLOW2 = (0x6D, 0x5E, 0xF0)
COL_VIGNETTE = (0x06, 0x08, 0x21)
COL_ARM_B_TAIL = (0x8B, 0x5C, 0xF6)   # violet
COL_ARM_B_TIP = (0x22, 0xD3, 0xEE)    # cyan

DENSITIES = [
    ("mdpi", 48, 108),
    ("hdpi", 72, 162),
    ("xhdpi", 96, 216),
    ("xxhdpi", 144, 324),
    ("xxxhdpi", 192, 432),
]


# ----------------------------------------------------------------------------
# Low-level numpy painters (SS = supersampling factor applied to canvas size)
# ----------------------------------------------------------------------------

def _grid(size: int):
    a = np.arange(size, dtype=np.float32)
    return np.meshgrid(a, a)  # xs, ys


def _capsule_mask(xs, ys, p0, p1, radius):
    """Alpha for a rounded-cap stroke from p0 to p1 (both in canvas px)."""
    px, py = xs - p0[0], ys - p0[1]
    vx, vy = p1[0] - p0[0], p1[1] - p0[1]
    L2 = vx * vx + vy * vy
    t = np.clip((px * vx + py * vy) / L2, 0.0, 1.0)
    dx, dy = px - t * vx, py - t * vy
    d = np.sqrt(dx * dx + dy * dy)
    return np.clip(radius - d + 0.5, 0.0, 1.0).astype(np.float32)


def _line_t(xs, ys, tail, tip):
    """Position along the tail->tip axis, 0..1 (clamped for caps)."""
    px, py = xs - tail[0], ys - tail[1]
    vx, vy = tip[0] - tail[0], tip[1] - tail[1]
    return np.clip((px * vx + py * vy) / (vx * vx + vy * vy), 0.0, 1.0)


def _lerp3(a, b, t):
    t = t[:, :, None] if t.ndim == 2 else t
    return np.array(a, np.float32) + (np.array(b, np.float32) - np.array(a, np.float32)) * t


def _composite(dst, src_rgb, alpha):
    a = alpha[:, :, None].astype(np.float32)
    dst[...] = (np.array(src_rgb, np.float32) * a + dst * (1.0 - a))


def _radial(xs, ys, cx, cy, r0, r1, stops):
    """Radial gradient alpha: stops = [(offset, alpha), ...] piecewise linear."""
    d = np.sqrt((xs - cx) ** 2 + (ys - cy) ** 2) / (r1 - r0)
    d = np.clip(d, 0.0, 1.0)
    off = np.array([s[0] for s in stops], np.float32)
    val = np.array([s[1] for s in stops], np.float32)
    return np.interp(d.ravel(), off, val).reshape(d.shape).astype(np.float32)


def paint_background(size: int):
    xs, ys = _grid(size)
    img = np.zeros((size, size, 3), np.float32)
    # diagonal base gradient  (#1A1F52 -> #1E1B4B @0.55 -> #312E81)
    t = np.clip((xs + ys) / (2.0 * size), 0.0, 1.0)
    base = np.where(
        (t / 0.55)[:, :, None] < 1.0,
        _lerp3(COL_BG0, COL_BG1, t / 0.55),
        _lerp3(COL_BG1, COL_BG2, (t - 0.55) / 0.45),
    )
    img[...] = base
    # violet glow behind the mark
    glow = _radial(xs, ys, size * 0.5, size * (182 / 432), 0, size * (248 / 432),
                   [(0.0, 0.58), (0.5, 0.18), (1.0, 0.0)])
    g1 = _lerp3(COL_GLOW, COL_GLOW2, np.clip((xs + ys) / (2.0 * size), 0, 1) / 0.75)
    _composite(img, g1, glow)
    # vignette
    vig = _radial(xs, ys, size * 0.5, size * 0.5, size * (0.7 * 308 / 432), size * (308 / 432),
                  [(0.0, 0.0), (1.0, 0.42)])
    _composite(img, COL_VIGNETTE, vig)
    return np.clip(img, 0, 255).astype(np.uint8)


def _spark_outline(size: int, cx, cy):
    """Sample the 4-point sparkle's cubic outline as a polygon (canvas px)."""
    k1, k2 = SPARK_K1 / 432 * size, SPARK_K2 / 432 * size
    R = SPARK_R / 432 * size
    pts = []
    anchors = [
        (cx, cy - R),  # top
        (cx + R, cy),  # right
        (cx + R * 0, cy + R),  # bottom
        (cx - R, cy),  # left
    ]
    # per-segment control points, clockwise from top (mirrors brand/src/foreground.svg)
    seg = [
        ((cx + k1, cy - k2), (cx + k2, cy - k1)),
        ((cx + k2, cy + k1), (cx + k1, cy + k2)),
        ((cx - k1, cy + k2), (cx - k2, cy + k1)),
        ((cx - k2, cy - k1), (cx - k1, cy - k2)),
    ]
    n = 96
    for i in range(4):
        p0 = np.array(anchors[i], np.float64)
        p3 = np.array(anchors[(i + 1) % 4], np.float64)
        c1, c2 = np.array(seg[i][0], np.float64), np.array(seg[i][1], np.float64)
        for j in range(n):
            s = j / n
            b = ((1 - s) ** 3) * p0 + 3 * ((1 - s) ** 2) * s * c1 \
                + 3 * (1 - s) * (s ** 2) * c2 + (s ** 3) * p3
            pts.append(b)
    return np.array(pts)


def paint_mark(size: int, scale: float = 1.0, mono: bool = False,
               center=(216.0, 216.0)) -> np.ndarray:
    """RGBA float canvas with the X mark. scale/center allow the legacy tile."""
    s = scale / 432.0 * size
    s_center = (center[0] / 432 * size, center[1] / 432 * size)

    def pt(p):
        return (s_center[0] + (p[0] - 216) * s, s_center[1] + (p[1] - 216) * s)

    xs, ys = _grid(size)
    rgba = np.zeros((size, size, 4), np.float32)

    # --- arm A (white), full length; arm B passes over it at the crossing ---
    a_alpha = _capsule_mask(xs, ys, pt(ARM_A_TL), pt(ARM_A_BR), ARM_R * s)
    _composite(rgba[:, :, :3], (255, 255, 255), a_alpha)
    rgba[:, :, 3] = np.maximum(rgba[:, :, 3], a_alpha)

    # --- arm B (violet -> cyan gradient, or flat white for mono) ---
    b_alpha = _capsule_mask(xs, ys, pt(ARM_B_TR), pt(ARM_B_BL), ARM_R * s)
    if mono:
        col = np.broadcast_to((255.0, 255.0, 255.0), (size, size, 3)).copy()
    else:
        t = _line_t(xs, ys, pt(ARM_B_BL), pt(ARM_B_TR))
        col = _lerp3(COL_ARM_B_TAIL, COL_ARM_B_TIP, t)
    _composite(rgba[:, :, :3], col, b_alpha)
    rgba[:, :, 3] = np.maximum(rgba[:, :, 3], b_alpha)

    # --- sparkle (white) ---
    cx, cy = pt((SPARK_CX, SPARK_CY))
    poly = _spark_outline(size, cx, cy)
    mask_img = Image.fromarray(np.zeros((size, size), np.uint8))
    ImageDraw.Draw(mask_img).polygon(tuple(map(tuple, poly)), fill=255)
    s_alpha = np.array(mask_img, np.float32) / 255.0
    _composite(rgba[:, :, :3], (255, 255, 255), s_alpha)
    rgba[:, :, 3] = np.maximum(rgba[:, :, 3], s_alpha)

    rgba[:, :, 3] *= 255.0  # output alpha in 0..255 (image convention)
    return rgba


# ----------------------------------------------------------------------------
# Output helpers
# ----------------------------------------------------------------------------

SS = 4
S = 432 * SS  # 1728 supersampled canvas


def save_layer(name: str, arr: np.ndarray) -> None:
    for dpi, _legacy, layer_px in DENSITIES:
        folder = RES / f"mipmap-{dpi}"
        folder.mkdir(parents=True, exist_ok=True)
        im = Image.fromarray(np.clip(arr, 0, 255).astype(np.uint8)).convert("RGBA")
        if layer_px < S:
            im = im.resize((layer_px, layer_px), Image.LANCZOS)
        im.save(folder / name.format(dpi=dpi), optimize=True)


def main() -> None:
    print(f"rendering at {S}px supersample...")
    bg = paint_background(S)
    fg = paint_mark(S)                                   # brand colors
    mono = paint_mark(S, mono=True)                      # flat white

    # Adaptive layers.
    save_layer("ic_launcher_background.png", bg)
    save_layer("ic_launcher_foreground.png", fg)
    save_layer("ic_launcher_monochrome.png", mono)
    print("adaptive layers done")

    # Legacy full tile: background + mark at 72%.
    tile = bg.astype(np.float32).copy()
    _composite(tile, fg[:, :, :3], fg[:, :, 3] / 255.0)
    tile = np.concatenate([tile, np.full((S, S, 1), 255, np.uint8)], axis=-1).astype(np.uint8)
    for dpi, legacy_px, _layer in DENSITIES:
        folder = RES / f"mipmap-{dpi}"
        im = Image.fromarray(tile).resize((legacy_px, legacy_px), Image.LANCZOS)
        im.save(folder / "ic_launcher.png", optimize=True)
    print("legacy tiles done")

    # Notification small icons (white monochrome mark, 24dp).
    STAT_DENSITIES = [("mdpi", 24), ("hdpi", 36), ("xhdpi", 48), ("xxhdpi", 72), ("xxxhdpi", 96)]
    stat_master = Image.fromarray(np.clip(mono, 0, 255).astype(np.uint8))
    for dpi, px in STAT_DENSITIES:
        folder = RES / f"drawable-{dpi}"
        folder.mkdir(parents=True, exist_ok=True)
        stat_master.resize((px, px), Image.LANCZOS).save(folder / "ic_stat_maginx.png", optimize=True)
    print("notification icons done")

    # Web favicon.
    tile_im = Image.fromarray(tile)
    sizes = [(s, s) for s in (16, 24, 32, 48)]
    tile_im.save(ROOT / "web-ui" / "public" / "favicon.ico", format="ICO",
                 sizes=sizes, optimize=True)
    print("favicon done")

    # Previews for review.
    prev = SRC.parent / "preview"
    prev.mkdir(exist_ok=True)

    def to_im(arr):
        return Image.fromarray(np.clip(arr, 0, 255).astype(np.uint8))

    comp = Image.alpha_composite(
        Image.new("RGBA", (S, S), (0, 0, 0, 0)),
        to_im(np.dstack([bg, np.full((S, S), 255, np.uint8)])),
    )
    comp = Image.alpha_composite(comp, to_im(fg.astype(np.uint8)))

    def circle(d, s=512):
        r = s // 2
        d.ellipse((0, 0, s, s), fill=255)

    def squircle(d, s=512):
        d.rounded_rectangle((int(s * 0.03), int(s * 0.03), s - int(s * 0.03), s - int(s * 0.03)),
                            radius=int(s * 0.23), fill=255)

    Image.new("RGBA", (0, 0))  # noop keep import
    for name, fn in (("preview_circle_512.png", circle), ("preview_squircle_512.png", squircle)):
        im = comp.resize((512, 512), Image.LANCZOS)
        m = Image.new("L", (512, 512), 0)
        fn(ImageDraw.Draw(m))
        out = Image.new("RGBA", (512, 512), (0, 0, 0, 0))
        out.paste(im, (0, 0), m)
        out.save(prev / name)

    # Monochrome tinted: themed-icon look on dark and light surfaces.
    for name, surface, tint in (
        ("preview_monochrome_dark.png", (18, 20, 38), (255, 255, 255)),
        ("preview_monochrome_light.png", (244, 243, 250), (31, 32, 71)),
    ):
        bgp = Image.new("RGBA", (512, 512), surface + (255,))
        layer = to_im(mono.astype(np.uint8)).resize((512, 512), Image.LANCZOS)
        r, g, b, a = layer.split()
        tinted = Image.merge("RGBA", (r.point(lambda _v: tint[0]),
                                      g.point(lambda _v: tint[1]),
                                      b.point(lambda _v: tint[2]), a))
        bgp = Image.alpha_composite(bgp, tinted)
        m = Image.new("L", (512, 512), 0)
        ImageDraw.Draw(m).ellipse((0, 0, 512, 512), fill=255)
        out = Image.new("RGBA", (512, 512), (0, 0, 0, 0))
        out.paste(bgp, (0, 0), m)
        out.save(prev / name)

    # Foreground over flat light surface (worst case for in-app morph shape).
    flat = Image.new("RGBA", (512, 512), (247, 246, 252, 255))
    flat = Image.alpha_composite(flat, to_im(fg.astype(np.uint8)).resize((512, 512), Image.LANCZOS))
    flat.save(prev / "preview_fg_on_light.png")

    # The real smallest tile, 4x nearest for legibility judgment.
    Image.open(RES / "mipmap-mdpi" / "ic_launcher.png").resize((192, 192), Image.NEAREST) \
        .save(prev / "preview_48px_nearest.png")

    print("previews done ->", prev)


if __name__ == "__main__":
    main()

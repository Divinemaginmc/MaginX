package com.maginx.agent.ui.pages.chat

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Canvas as BitmapCanvas
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope
import androidx.compose.ui.graphics.drawscope.DrawScope
import com.maginx.agent.ui.theme.LocalDarkMode
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Gemini 风格动态渐变背景。
 *
 * 原理:
 *  1. 底层一个线性渐变(顶部偏蓝、底部偏白)。
 *  2. 上面叠几个 radialGradient 光斑(中心有色 → 边缘透明),天生就是柔的。
 *  3. 每个光斑用一个独立周期的无限动画,沿正弦/余弦轨迹缓慢漂移。
 *
 * 不依赖 Modifier.blur,全 API 级别可用,性能也更好。
 */
@Composable
fun MeshGradientBackground(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit = {},
) {
    val transition = rememberInfiniteTransition(label = "aurora")

    // 每个光斑一个相位(0..2π),不同时长 → 错落漂移,避免整齐划一
    // 增加 loops 参数，按需放大目标值和总动画时长
    @Composable
    fun phase(durationMillis: Int, loops: Int, label: String) = transition.animateFloat(
        initialValue = 0f,
        targetValue = (2 * PI * loops).toFloat(),
        animationSpec = infiniteRepeatable(tween(durationMillis * loops, easing = LinearEasing)),
        label = label,
    )
    // 针对各自身上的乘数，传入消除小数所需的最小公倍数圈数
    // 不在此处读值: 相位在 draw 闭包里读, 每帧只触发重绘而不是重组
    // Slow drift (one cycle per 55–80s) keeps the atmosphere alive without distracting motion.
    val p1 = phase(55_000, loops = 1, "p1")
    val p2 = phase(68_000, loops = 1, "p2")
    val p3 = phase(80_000, loops = 1, "p3")
    val p4 = phase(73_000, loops = 1, "p4")

    val dark = LocalDarkMode.current
    // 颜色表和渐变表只随深浅色模式变化, 避免每帧新建数组导致背景 modifier 重绘
    val palette = remember(dark) {
        BlobPalette(
            baseGradient = if (dark) {
                // Midnight ink instead of dead black; depth stays subtle behind messages.
                arrayOf(
                    0.0f to Color(0xFF070A12),
                    0.38f to Color(0xFF0B1120),
                    0.72f to Color(0xFF0D1020),
                    1.0f to Color(0xFF070910),
                )
            } else {
                // 亮色:顶部偏蓝,向下渐隐到白
                arrayOf(
                    0.0f to Color(0xFFAFD0F2),
                    0.22f to Color(0xFFCBE0F6),
                    0.45f to Color(0xFFF1F7FD),
                    0.65f to Color(0xFFFFFFFF),
                    1.0f to Color(0xFFFFFFFF),
                )
            },
            // Low-alpha blue/violet light blooms; pre-rendered once and reused during the slow drift.
            blobs = if (dark) {
                listOf(
                    BlobSpec(Color(0xFF397BFF), 0.17f),
                    BlobSpec(Color(0xFF7B65F2), 0.12f),
                    BlobSpec(Color(0xFF37B9E8), 0.11f),
                    BlobSpec(Color(0xFF526DCC), 0.10f),
                )
            } else {
                listOf(
                    BlobSpec(Color(0xFF9EC5F0), 0.46f),
                    BlobSpec(Color(0xFFA8E6E0), 0.30f),
                    BlobSpec(Color(0xFFB6D7F2), 0.34f),
                    BlobSpec(Color(0xFFC6B7FF), 0.26f),
                )
            },
        )
    }

    // 尺寸只在首次测量/旋转时变化, 光斑位图只随它重建
    var boxSize by remember { mutableStateOf(IntSize.Zero) }
    val blobImages = remember(palette, boxSize) {
        makeBlobImages(palette.blobs, boxSize)
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(colorStops = palette.baseGradient))
            .onSizeChanged { boxSize = it },
    ) {
        Canvas(Modifier.fillMaxSize()) {
            drawBlobs(
                images = blobImages,
                p1 = { p1.value },
                p2 = { p2.value },
                p3 = { p3.value },
                p4 = { p4.value },
            )
        }

        content()
    }
}

/** 光斑规格: 颜色 + 中心不透明度。 */
private data class BlobSpec(
    val color: Color,
    val centerAlpha: Float,
)

/** 背景配色, 只随深浅色模式重建。 */
private data class BlobPalette(
    val baseGradient: Array<Pair<Float, Color>>,
    val blobs: List<BlobSpec>,
)

// 各光斑半径占屏幕较长边的比例(蓝 / 青 / 淡蓝 / 暖)
private val radiusFactors = floatArrayOf(0.36f, 0.28f, 0.30f, 0.26f)

// 光斑位图降到 1/3 尺寸: 光斑是极柔的渐变, 放大后视觉上无差别, 内存省 9 成
private const val BLOB_TEXTURE_SCALE = 0.33f

/**
 * 把每个光斑预渲染成一张(降采样的)径向渐变位图。
 *
 * 光斑的渐变本身不变, 只有圆心在动, 所以整块渐变只在这里画一次;
 * 之后每帧只做廉价的 drawImage 贴图, 而不是每帧重建/填充渐变着色器。
 * 尺寸或主题变化时由 remember 重新触发本函数。
 */
private fun makeBlobImages(blobs: List<BlobSpec>, size: IntSize): Array<ImageBitmap> {
    val r = maxOf(size.width, size.height).toFloat()
    if (r <= 0f) return emptyArray()
    return blobs.mapIndexed { i, spec ->
        val radius = r * radiusFactors[i]
        val fullDiameter = (radius * 2).toInt().coerceAtLeast(2)
        // 位图本身降采样到 1/3, 贴回去时再放大
        val diameter = (fullDiameter * BLOB_TEXTURE_SCALE).toInt().coerceAtLeast(2)
        val half = diameter / 2f
        val bitmap = ImageBitmap(diameter, diameter)
        CanvasDrawScope().draw(
            density = Density(1f),
            layoutDirection = LayoutDirection.Ltr,
            canvas = BitmapCanvas(bitmap),
            size = Size(diameter.toFloat(), diameter.toFloat()),
        ) {
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(spec.color.copy(alpha = spec.centerAlpha), Color.Transparent),
                    center = Offset(half, half),
                    radius = half,
                ),
                center = Offset(half, half),
                radius = half,
            )
        }
        bitmap
    }.toTypedArray()
}

/**
 * 把预渲染的光斑位图贴到漂移后的圆心上, 每帧只有 4 次 drawImage。
 * 相位通过采样 lambda 在 draw 时读取(而不是组合时), 动画帧只触发重绘。
 */
private fun DrawScope.drawBlobs(
    images: Array<ImageBitmap>,
    p1: () -> Float,
    p2: () -> Float,
    p3: () -> Float,
    p4: () -> Float,
) {
    val w = size.width
    val h = size.height
    // 光斑半径取屏幕较长边的比例, 够大才柔
    val r = maxOf(w, h)
    if (images.isEmpty() || r <= 0f) return
    val phases = floatArrayOf(p1(), p2(), p3(), p4())
    // 圆心轨迹(和原来一致)
    val centers = arrayOf(
        Offset(
            w * 0.48f + sin(phases[0]) * w * 0.38f,
            h * 0.08f + cos(phases[0] * 1.15f) * h * 0.18f,
        ),
        Offset(
            w * 0.18f + sin(phases[1] + PI.toFloat() * 0.55f) * w * 0.30f,
            h * 0.24f + cos(phases[1]) * h * 0.20f,
        ),
        Offset(
            w * 0.82f + sin(phases[2] + PI.toFloat() * 0.9f) * w * -0.34f,
            h * 0.12f + cos(phases[2] * 0.9f) * h * 0.18f,
        ),
        Offset(
            w * 0.58f + sin(phases[3] + PI.toFloat() * 1.25f) * w * 0.28f,
            h * 0.34f + cos(phases[3] * 1.1f) * h * 0.16f,
        ),
    )
    for (i in images.indices) {
        val image = images[i]
        val radius = r * radiusFactors[i]
        val dst = (radius * 2).toInt()
        drawImage(
            image = image,
            srcOffset = IntOffset.Zero,
            srcSize = IntSize(image.width, image.height),
            dstOffset = IntOffset(
                (centers[i].x - radius).toInt(),
                (centers[i].y - radius).toInt(),
            ),
            dstSize = IntSize(dst, dst),
        )
    }
}

package com.maginx.agent.ui.components.brand

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp

/** MaginX's own glass-blue M mark and crisp wordmark. Static drawing keeps it cheap to render. */
@Composable
fun MaginXWordmark(modifier: Modifier = Modifier) {
    val blue = Color(0xFF3888FF)
    val violet = Color(0xFF866BFF)
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier.size(width = 46.dp, height = 42.dp),
            contentAlignment = Alignment.Center,
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(
                        Brush.radialGradient(
                            colors = listOf(blue.copy(alpha = 0.18f), violet.copy(alpha = 0.07f), Color.Transparent),
                        ),
                        CircleShape,
                    ),
            )
            Canvas(Modifier.size(width = 42.dp, height = 34.dp)) {
                val w = size.width
                val h = size.height
                val mark = Path().apply {
                    moveTo(w * 0.08f, h * 0.86f)
                    cubicTo(w * 0.14f, h * 0.61f, w * 0.17f, h * 0.16f, w * 0.28f, h * 0.12f)
                    cubicTo(w * 0.38f, h * 0.08f, w * 0.46f, h * 0.54f, w * 0.50f, h * 0.70f)
                    cubicTo(w * 0.55f, h * 0.52f, w * 0.64f, h * 0.08f, w * 0.75f, h * 0.12f)
                    cubicTo(w * 0.86f, h * 0.16f, w * 0.89f, h * 0.61f, w * 0.94f, h * 0.86f)
                    cubicTo(w * 0.96f, h * 0.98f, w * 0.83f, h * 1.02f, w * 0.79f, h * 0.90f)
                    lineTo(w * 0.73f, h * 0.54f)
                    lineTo(w * 0.57f, h * 0.90f)
                    cubicTo(w * 0.54f, h * 0.98f, w * 0.47f, h * 0.98f, w * 0.43f, h * 0.90f)
                    lineTo(w * 0.27f, h * 0.54f)
                    lineTo(w * 0.21f, h * 0.90f)
                    cubicTo(w * 0.19f, h * 1.02f, w * 0.05f, h * 0.98f, w * 0.08f, h * 0.86f)
                    close()
                }
                val gradient = Brush.linearGradient(
                    colors = listOf(Color(0xFF52D8FF), blue, violet),
                    start = Offset(0f, h),
                    end = Offset(w, 0f),
                )
                drawPath(mark, gradient)
                // Fine top-edge glint gives the mark a glass ribbon finish without a bitmap asset.
                val highlight = Path().apply {
                    moveTo(w * 0.20f, h * 0.36f)
                    cubicTo(w * 0.24f, h * 0.19f, w * 0.27f, h * 0.14f, w * 0.31f, h * 0.18f)
                }
                drawPath(
                    path = highlight,
                    color = Color.White.copy(alpha = 0.62f),
                    style = androidx.compose.ui.graphics.drawscope.Stroke(width = h * 0.035f),
                )
            }
        }
        Text(
            text = buildAnnotatedString {
                append("Magin ")
                withStyle(
                    SpanStyle(
                        brush = Brush.linearGradient(listOf(blue, violet)),
                        fontWeight = FontWeight.ExtraBold,
                    ),
                ) { append("X") }
            },
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.onSurface,
        )
    }
}

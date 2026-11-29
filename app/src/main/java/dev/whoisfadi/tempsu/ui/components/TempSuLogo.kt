package dev.whoisfadi.tempsu.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun TempSuLogo(
    modifier: Modifier = Modifier,
    size: Dp = 44.dp
) {
    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary
    val container = MaterialTheme.colorScheme.primaryContainer

    Box(
        modifier = modifier
            .size(size)
            .clip(RoundedCornerShape(14.dp))
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(container, MaterialTheme.colorScheme.surfaceContainerHigh)
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(size * 0.68f)) {
            val w = this.size.width
            val h = this.size.height

            val shieldPath = Path().apply {
                moveTo(w * 0.50f, h * 0.08f)
                lineTo(w * 0.88f, h * 0.24f)
                lineTo(w * 0.88f, h * 0.54f)
                cubicTo(
                    w * 0.88f, h * 0.76f,
                    w * 0.70f, h * 0.90f,
                    w * 0.50f, h * 0.96f
                )
                cubicTo(
                    w * 0.30f, h * 0.90f,
                    w * 0.12f, h * 0.76f,
                    w * 0.12f, h * 0.54f
                )
                lineTo(w * 0.12f, h * 0.24f)
                close()
            }

            drawPath(
                path = shieldPath,
                color = primary,
                style = Stroke(
                    width = w * 0.08f,
                    join = StrokeJoin.Round
                )
            )

            val promptPath = Path().apply {
                moveTo(w * 0.31f, h * 0.41f)
                lineTo(w * 0.46f, h * 0.52f)
                lineTo(w * 0.31f, h * 0.63f)
            }
            drawPath(
                path = promptPath,
                color = primary,
                style = Stroke(
                    width = w * 0.085f,
                    cap = StrokeCap.Round,
                    join = StrokeJoin.Round
                )
            )

            drawLine(
                color = secondary,
                start = Offset(w * 0.52f, h * 0.63f),
                end = Offset(w * 0.69f, h * 0.63f),
                strokeWidth = w * 0.085f,
                cap = StrokeCap.Round
            )
        }
    }
}

package dev.whoisfadi.tempsu.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.whoisfadi.tempsu.ui.theme.AccentCyan
import dev.whoisfadi.tempsu.ui.theme.AccentTeal

@Composable
fun TempSuMark(
    modifier: Modifier = Modifier,
    size: Dp = 36.dp,
    primaryColor: Color = AccentCyan,
    pulseColor: Color = AccentTeal,
    glyphColor: Color = MaterialTheme.colorScheme.onSurface
) {
    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height

        // Shield outline
        val shieldPath = Path().apply {
            moveTo(w * 0.50f, h * 0.08f)
            lineTo(w * 0.86f, h * 0.23f)
            lineTo(w * 0.86f, h * 0.54f)
            cubicTo(
                w * 0.86f, h * 0.74f,
                w * 0.69f, h * 0.87f,
                w * 0.50f, h * 0.94f
            )
            cubicTo(
                w * 0.31f, h * 0.87f,
                w * 0.14f, h * 0.74f,
                w * 0.14f, h * 0.54f
            )
            lineTo(w * 0.14f, h * 0.23f)
            close()
        }

        drawPath(
            path = shieldPath,
            color = primaryColor.copy(alpha = 0.12f)
        )
        drawPath(
            path = shieldPath,
            color = primaryColor,
            style = Stroke(
                width = w * 0.065f,
                cap = StrokeCap.Round,
                join = StrokeJoin.Round
            )
        )

        // Superuser '#' symbol
        val strokeWidth = w * 0.068f
        drawLine(
            color = glyphColor,
            start = Offset(w * 0.42f, h * 0.35f),
            end = Offset(w * 0.36f, h * 0.67f),
            strokeWidth = strokeWidth,
            cap = StrokeCap.Round
        )
        drawLine(
            color = glyphColor,
            start = Offset(w * 0.64f, h * 0.35f),
            end = Offset(w * 0.58f, h * 0.67f),
            strokeWidth = strokeWidth,
            cap = StrokeCap.Round
        )
        drawLine(
            color = glyphColor,
            start = Offset(w * 0.31f, h * 0.45f),
            end = Offset(w * 0.69f, h * 0.45f),
            strokeWidth = strokeWidth,
            cap = StrokeCap.Round
        )
        drawLine(
            color = glyphColor,
            start = Offset(w * 0.29f, h * 0.58f),
            end = Offset(w * 0.67f, h * 0.58f),
            strokeWidth = strokeWidth,
            cap = StrokeCap.Round
        )

        // Ephemeral indicator dot
        drawCircle(
            color = pulseColor,
            radius = w * 0.06f,
            center = Offset(w * 0.73f, h * 0.28f)
        )
    }
}

@Composable
fun TempSuBrandHeader(
    modifier: Modifier = Modifier,
    subtitle: String? = "Ephemeral Root Session Shell"
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TempSuMark(size = 38.dp)
        Column {
            Text(
                text = buildAnnotatedString {
                    withStyle(
                        SpanStyle(
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.Normal
                        )
                    ) {
                        append("temp")
                    }
                    withStyle(
                        SpanStyle(
                            color = AccentCyan,
                            fontWeight = FontWeight.Bold
                        )
                    ) {
                        append("SU")
                    }
                },
                style = MaterialTheme.typography.headlineMedium
            )
            if (subtitle != null) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

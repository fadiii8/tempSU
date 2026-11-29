package dev.whoisfadi.tempsu.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.whoisfadi.tempsu.ui.theme.LocalGlassPalette

/**
 * Lightweight animated ambient backdrop that creates soft Liquid Glass depth
 * without expensive per-frame blur passes.
 */
@Composable
fun LiquidGlassBackground(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    val glass = LocalGlassPalette.current
    val transition = rememberInfiniteTransition(label = "liquid_backdrop")
    val drift by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 14000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "orb_drift"
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(glass.backgroundBase)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height

            val primaryCenter = Offset(
                x = w * (0.22f + 0.14f * drift),
                y = h * (0.16f + 0.06f * drift)
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        glass.orbPrimary.copy(alpha = if (glass.isDark) 0.55f else 0.72f),
                        Color.Transparent
                    ),
                    center = primaryCenter,
                    radius = w * 0.85f
                ),
                radius = w * 0.85f,
                center = primaryCenter
            )

            val secondaryCenter = Offset(
                x = w * (0.82f - 0.12f * drift),
                y = h * (0.78f - 0.08f * drift)
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        glass.orbSecondary.copy(alpha = if (glass.isDark) 0.48f else 0.65f),
                        Color.Transparent
                    ),
                    center = secondaryCenter,
                    radius = w * 0.8f
                ),
                radius = w * 0.8f,
                center = secondaryCenter
            )
        }
        content()
    }
}

/**
 * Layered translucent glass card with specular top-edge highlight,
 * thin directional glass border, and soft elevation shadow.
 */
@Composable
fun LiquidGlassCard(
    modifier: Modifier = Modifier,
    elevated: Boolean = false,
    cornerRadius: Dp = 24.dp,
    contentPadding: Dp = 20.dp,
    content: @Composable ColumnScope.() -> Unit
) {
    val glass = LocalGlassPalette.current
    val shape: Shape = RoundedCornerShape(cornerRadius)
    val baseSurface = if (elevated) glass.cardSurfaceElevated else glass.cardSurface

    val fillBrush = Brush.verticalGradient(
        colors = listOf(
            baseSurface.copy(alpha = (baseSurface.alpha + 0.08f).coerceAtMost(0.95f)),
            baseSurface
        )
    )
    val borderBrush = Brush.verticalGradient(
        colors = listOf(
            glass.borderTop,
            glass.borderBottom
        )
    )

    Column(
        modifier = modifier
            .shadow(
                elevation = if (elevated) 14.dp else 8.dp,
                shape = shape,
                ambientColor = glass.shadowColor,
                spotColor = glass.shadowColor
            )
            .clip(shape)
            .background(fillBrush)
            .border(width = 1.dp, brush = borderBrush, shape = shape)
            .padding(contentPadding),
        content = content
    )
}

@Composable
fun StatusPill(
    label: String,
    accentColor: Color,
    modifier: Modifier = Modifier
) {
    val animatedAccent by animateColorAsState(
        targetValue = accentColor,
        animationSpec = tween(durationMillis = 300),
        label = "status_pill_color"
    )
    val glass = LocalGlassPalette.current

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(50),
        color = animatedAccent.copy(alpha = if (glass.isDark) 0.16f else 0.12f),
        border = BorderStroke(1.dp, animatedAccent.copy(alpha = 0.45f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(animatedAccent)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                color = animatedAccent
            )
        }
    }
}

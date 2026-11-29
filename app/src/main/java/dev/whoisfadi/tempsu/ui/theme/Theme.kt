package dev.whoisfadi.tempsu.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import dev.whoisfadi.tempsu.data.ThemeMode

@Immutable
data class GlassPalette(
    val isDark: Boolean,
    val backgroundBase: Color,
    val orbPrimary: Color,
    val orbSecondary: Color,
    val cardSurface: Color,
    val cardSurfaceElevated: Color,
    val borderTop: Color,
    val borderBottom: Color,
    val highlightSheen: Color,
    val shadowColor: Color,
    val successAccent: Color,
    val warningAccent: Color,
    val errorAccent: Color,
    val neutralAccent: Color
)

private val DarkGlassPalette = GlassPalette(
    isDark = true,
    backgroundBase = DarkBackgroundBase,
    orbPrimary = DarkBackgroundOrbPrimary,
    orbSecondary = DarkBackgroundOrbSecondary,
    cardSurface = DarkGlassSurface,
    cardSurfaceElevated = DarkGlassSurfaceElevated,
    borderTop = DarkGlassBorderTop,
    borderBottom = DarkGlassBorderBottom,
    highlightSheen = DarkGlassHighlight,
    shadowColor = Color(0x66000000),
    successAccent = StatusEmerald,
    warningAccent = StatusAmber,
    errorAccent = StatusCoral,
    neutralAccent = StatusNeutralDark
)

private val LightGlassPalette = GlassPalette(
    isDark = false,
    backgroundBase = LightBackgroundBase,
    orbPrimary = LightBackgroundOrbPrimary,
    orbSecondary = LightBackgroundOrbSecondary,
    cardSurface = LightGlassSurface,
    cardSurfaceElevated = LightGlassSurfaceElevated,
    borderTop = LightGlassBorderTop,
    borderBottom = LightGlassBorderBottom,
    highlightSheen = LightGlassHighlight,
    shadowColor = Color(0x220F172A),
    successAccent = StatusEmeraldDark,
    warningAccent = StatusAmberDark,
    errorAccent = StatusCoralDark,
    neutralAccent = StatusNeutralLight
)

val LocalGlassPalette = staticCompositionLocalOf { DarkGlassPalette }

private val DarkColorScheme = darkColorScheme(
    primary = AccentCyan,
    onPrimary = Color(0xFF041E2F),
    secondary = AccentIndigo,
    onSecondary = Color(0xFF0E1336),
    background = DarkBackgroundBase,
    onBackground = Color(0xFFF1F5F9),
    surface = Color(0xFF0E1626),
    onSurface = Color(0xFFF1F5F9),
    surfaceVariant = Color(0xFF1A253B),
    onSurfaceVariant = Color(0xFF94A3B8),
    error = StatusCoral,
    onError = Color(0xFF2B0707)
)

private val LightColorScheme = lightColorScheme(
    primary = AccentCyanDark,
    onPrimary = Color.White,
    secondary = Color(0xFF4F46E5),
    onSecondary = Color.White,
    background = LightBackgroundBase,
    onBackground = Color(0xFF0F172A),
    surface = Color(0xFFF8FAFC),
    onSurface = Color(0xFF0F172A),
    surfaceVariant = Color(0xFFE2E8F0),
    onSurfaceVariant = Color(0xFF475569),
    error = StatusCoralDark,
    onError = Color.White
)

@Composable
fun TempSuTheme(
    themeMode: ThemeMode = ThemeMode.DARK,
    content: @Composable () -> Unit
) {
    val useDark = when (themeMode) {
        ThemeMode.DARK -> true
        ThemeMode.LIGHT -> false
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
    }

    val colorScheme = if (useDark) DarkColorScheme else LightColorScheme
    val glassPalette = if (useDark) DarkGlassPalette else LightGlassPalette

    CompositionLocalProvider(LocalGlassPalette provides glassPalette) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = TempSuTypography,
            content = content
        )
    }
}

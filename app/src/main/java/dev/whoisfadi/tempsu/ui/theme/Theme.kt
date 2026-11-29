package dev.whoisfadi.tempsu.ui.theme

<<<<<<< HEAD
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
=======
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import dev.whoisfadi.tempsu.settings.ThemeMode

private val DarkColorScheme = darkColorScheme(
    primary = AccentCyan,
    onPrimary = Color(0xFF041E2B),
    primaryContainer = AccentCyanMuted,
    onPrimaryContainer = Color(0xFFBAE6FD),
    secondary = AccentTeal,
    onSecondary = Color(0xFF03231E),
    secondaryContainer = AccentTealMuted,
    onSecondaryContainer = Color(0xFF99F6E4),
    tertiary = StatusAmber,
    background = CharcoalBg,
    onBackground = TextPrimaryDark,
    surface = CharcoalSurface,
    onSurface = TextPrimaryDark,
    surfaceVariant = CharcoalSurfaceVariant,
    onSurfaceVariant = TextSecondaryDark,
    surfaceContainer = CharcoalSurfaceElevated,
    surfaceContainerHigh = CharcoalSurfaceVariant,
    outline = CharcoalOutline,
    outlineVariant = CharcoalOutlineSubtle,
    error = StatusCoral,
    errorContainer = StatusCoralMuted,
    onErrorContainer = Color(0xFFFECACA)
)

private val LightColorScheme = lightColorScheme(
    primary = LightAccentCyan,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFE0F2FE),
    onPrimaryContainer = Color(0xFF0C4A6E),
    secondary = LightAccentTeal,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFCCFBF1),
    onSecondaryContainer = Color(0xFF134E4A),
    background = LightBg,
    onBackground = TextPrimaryLight,
    surface = LightSurface,
    onSurface = TextPrimaryLight,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = TextSecondaryLight,
    surfaceContainer = LightSurface,
    surfaceContainerHigh = LightSurfaceVariant,
    outline = LightOutline,
    outlineVariant = Color(0xFFE2E8F0)
>>>>>>> 71bf46a1dc25c38d9e89c14e39e02f486b25cb8a
)

@Composable
fun TempSuTheme(
    themeMode: ThemeMode = ThemeMode.DARK,
<<<<<<< HEAD
    content: @Composable () -> Unit
) {
    val useDark = when (themeMode) {
=======
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val isDark = when (themeMode) {
>>>>>>> 71bf46a1dc25c38d9e89c14e39e02f486b25cb8a
        ThemeMode.DARK -> true
        ThemeMode.LIGHT -> false
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
    }

<<<<<<< HEAD
    val colorScheme = if (useDark) DarkColorScheme else LightColorScheme
    val glassPalette = if (useDark) DarkGlassPalette else LightGlassPalette

    CompositionLocalProvider(LocalGlassPalette provides glassPalette) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = TempSuTypography,
            content = content
        )
    }
=======
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (isDark) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        isDark -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = TempSuTypography,
        content = content
    )
>>>>>>> 71bf46a1dc25c38d9e89c14e39e02f486b25cb8a
}

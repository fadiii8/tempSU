package dev.whoisfadi.tempsu.settings

enum class ThemeMode(val label: String) {
    DARK("Dark"),
    LIGHT("Light"),
    SYSTEM("System Default")
}

data class UserPreferences(
    val themeMode: ThemeMode = ThemeMode.DARK,
    val dynamicColor: Boolean = false,
    val animationsEnabled: Boolean = true,
    val autoCheckOnLaunch: Boolean = true,
    val verboseDiagnostics: Boolean = false,
    val confirmBeforeEndSession: Boolean = true
)

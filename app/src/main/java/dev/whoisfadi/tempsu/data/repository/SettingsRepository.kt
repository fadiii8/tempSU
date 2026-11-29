package dev.whoisfadi.tempsu.data.repository

import android.content.Context
import dev.whoisfadi.tempsu.data.model.AppSettings
import dev.whoisfadi.tempsu.data.model.ThemeMode
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class SettingsRepository(context: Context) {

    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    private val _settings = MutableStateFlow(loadSettings())
    val settings: StateFlow<AppSettings> = _settings.asStateFlow()

    private fun loadSettings(): AppSettings {
        val themeOrdinal = prefs.getInt(KEY_THEME_MODE, ThemeMode.DARK.ordinal)
        val themeMode = ThemeMode.entries.getOrElse(themeOrdinal) { ThemeMode.DARK }
        return AppSettings(
            themeMode = themeMode,
            dynamicColorEnabled = prefs.getBoolean(KEY_DYNAMIC_COLOR, true),
            showDemoBanner = prefs.getBoolean(KEY_SHOW_DEMO_BANNER, true),
            verboseDiagnostics = prefs.getBoolean(KEY_VERBOSE_DIAGNOSTICS, true)
        )
    }

    fun setThemeMode(mode: ThemeMode) {
        prefs.edit().putInt(KEY_THEME_MODE, mode.ordinal).apply()
        _settings.update { it.copy(themeMode = mode) }
    }

    fun setDynamicColorEnabled(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_DYNAMIC_COLOR, enabled).apply()
        _settings.update { it.copy(dynamicColorEnabled = enabled) }
    }

    fun setShowDemoBanner(show: Boolean) {
        prefs.edit().putBoolean(KEY_SHOW_DEMO_BANNER, show).apply()
        _settings.update { it.copy(showDemoBanner = show) }
    }

    fun setVerboseDiagnostics(verbose: Boolean) {
        prefs.edit().putBoolean(KEY_VERBOSE_DIAGNOSTICS, verbose).apply()
        _settings.update { it.copy(verboseDiagnostics = verbose) }
    }

    private companion object {
        const val PREFS_NAME = "tempsu_prefs"
        const val KEY_THEME_MODE = "theme_mode"
        const val KEY_DYNAMIC_COLOR = "dynamic_color"
        const val KEY_SHOW_DEMO_BANNER = "show_demo_banner"
        const val KEY_VERBOSE_DIAGNOSTICS = "verbose_diagnostics"
    }
}

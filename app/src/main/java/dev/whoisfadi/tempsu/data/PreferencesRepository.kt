package dev.whoisfadi.tempsu.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "tempsu_prefs")

enum class ThemeMode {
    DARK,
    LIGHT,
    SYSTEM
}

data class UserPreferences(
    val themeMode: ThemeMode = ThemeMode.DARK,
    val autoVerifyOnLaunch: Boolean = false,
    val diagnosticLoggingEnabled: Boolean = false,
    val startOnBootPreference: Boolean = false
)

class PreferencesRepository(private val context: Context) {

    private object Keys {
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val AUTO_VERIFY_ON_LAUNCH = booleanPreferencesKey("auto_verify_on_launch")
        val DIAGNOSTIC_LOGGING = booleanPreferencesKey("diagnostic_logging")
        val START_ON_BOOT_PREF = booleanPreferencesKey("start_on_boot_pref")
    }

    val preferencesFlow: Flow<UserPreferences> = context.dataStore.data.map { prefs ->
        val mode = prefs[Keys.THEME_MODE]?.let { raw ->
            runCatching { ThemeMode.valueOf(raw) }.getOrDefault(ThemeMode.DARK)
        } ?: ThemeMode.DARK

        UserPreferences(
            themeMode = mode,
            autoVerifyOnLaunch = prefs[Keys.AUTO_VERIFY_ON_LAUNCH] ?: false,
            diagnosticLoggingEnabled = prefs[Keys.DIAGNOSTIC_LOGGING] ?: false,
            startOnBootPreference = prefs[Keys.START_ON_BOOT_PREF] ?: false
        )
    }

    suspend fun setThemeMode(mode: ThemeMode) {
        context.dataStore.edit { it[Keys.THEME_MODE] = mode.name }
    }

    suspend fun setAutoVerifyOnLaunch(enabled: Boolean) {
        context.dataStore.edit { it[Keys.AUTO_VERIFY_ON_LAUNCH] = enabled }
    }

    suspend fun setDiagnosticLoggingEnabled(enabled: Boolean) {
        context.dataStore.edit { it[Keys.DIAGNOSTIC_LOGGING] = enabled }
    }

    suspend fun setStartOnBootPreference(enabled: Boolean) {
        context.dataStore.edit { it[Keys.START_ON_BOOT_PREF] = enabled }
    }
}

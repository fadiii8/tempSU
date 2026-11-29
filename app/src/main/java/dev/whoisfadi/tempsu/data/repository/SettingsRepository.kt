package dev.whoisfadi.tempsu.data.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dev.whoisfadi.tempsu.settings.ThemeMode
import dev.whoisfadi.tempsu.settings.UserPreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "tempsu_preferences")

class SettingsRepository(private val context: Context) {

    private object Keys {
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val DYNAMIC_COLOR = booleanPreferencesKey("dynamic_color")
        val ANIMATIONS_ENABLED = booleanPreferencesKey("animations_enabled")
        val AUTO_CHECK_ON_LAUNCH = booleanPreferencesKey("auto_check_on_launch")
        val VERBOSE_DIAGNOSTICS = booleanPreferencesKey("verbose_diagnostics")
        val CONFIRM_BEFORE_END_SESSION = booleanPreferencesKey("confirm_before_end_session")
    }

    val preferences: Flow<UserPreferences> = context.dataStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(androidx.datastore.preferences.core.emptyPreferences())
            } else {
                throw exception
            }
        }
        .map { prefs ->
            val themeName = prefs[Keys.THEME_MODE] ?: ThemeMode.DARK.name
            val themeMode = runCatching { ThemeMode.valueOf(themeName) }
                .getOrDefault(ThemeMode.DARK)
            UserPreferences(
                themeMode = themeMode,
                dynamicColor = prefs[Keys.DYNAMIC_COLOR] ?: false,
                animationsEnabled = prefs[Keys.ANIMATIONS_ENABLED] ?: true,
                autoCheckOnLaunch = prefs[Keys.AUTO_CHECK_ON_LAUNCH] ?: true,
                verboseDiagnostics = prefs[Keys.VERBOSE_DIAGNOSTICS] ?: false,
                confirmBeforeEndSession = prefs[Keys.CONFIRM_BEFORE_END_SESSION] ?: true
            )
        }

    suspend fun setThemeMode(mode: ThemeMode) {
        context.dataStore.edit { it[Keys.THEME_MODE] = mode.name }
    }

    suspend fun setDynamicColor(enabled: Boolean) {
        context.dataStore.edit { it[Keys.DYNAMIC_COLOR] = enabled }
    }

    suspend fun setAnimationsEnabled(enabled: Boolean) {
        context.dataStore.edit { it[Keys.ANIMATIONS_ENABLED] = enabled }
    }

    suspend fun setAutoCheckOnLaunch(enabled: Boolean) {
        context.dataStore.edit { it[Keys.AUTO_CHECK_ON_LAUNCH] = enabled }
    }

    suspend fun setVerboseDiagnostics(enabled: Boolean) {
        context.dataStore.edit { it[Keys.VERBOSE_DIAGNOSTICS] = enabled }
    }

    suspend fun setConfirmBeforeEndSession(enabled: Boolean) {
        context.dataStore.edit { it[Keys.CONFIRM_BEFORE_END_SESSION] = enabled }
    }
}

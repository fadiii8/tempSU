package dev.whoisfadi.tempsu.ui.screens.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import dev.whoisfadi.tempsu.data.model.AppSettings
import dev.whoisfadi.tempsu.data.model.ThemeMode
import dev.whoisfadi.tempsu.data.repository.SettingsRepository
import kotlinx.coroutines.flow.StateFlow

class SettingsViewModel(
    private val settingsRepository: SettingsRepository
) : ViewModel() {

    val settings: StateFlow<AppSettings> = settingsRepository.settings

    fun setThemeMode(mode: ThemeMode) = settingsRepository.setThemeMode(mode)

    fun setDynamicColorEnabled(enabled: Boolean) = settingsRepository.setDynamicColorEnabled(enabled)

    fun setShowDemoBanner(show: Boolean) = settingsRepository.setShowDemoBanner(show)

    fun setVerboseDiagnostics(verbose: Boolean) = settingsRepository.setVerboseDiagnostics(verbose)

    class Factory(
        private val settingsRepository: SettingsRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return SettingsViewModel(settingsRepository) as T
        }
    }
}

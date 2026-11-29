package dev.whoisfadi.tempsu.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import dev.whoisfadi.tempsu.backend.BackendDiagnosticEntry
import dev.whoisfadi.tempsu.backend.TempSuBackend
import dev.whoisfadi.tempsu.backend.TempSuSessionState
import dev.whoisfadi.tempsu.data.PreferencesRepository
import dev.whoisfadi.tempsu.data.ThemeMode
import dev.whoisfadi.tempsu.data.UserPreferences
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TempSuViewModel(
    private val backend: TempSuBackend,
    private val preferencesRepository: PreferencesRepository
) : ViewModel() {

    val sessionState: StateFlow<TempSuSessionState> = backend.state
    val diagnostics: StateFlow<List<BackendDiagnosticEntry>> = backend.diagnostics

    val preferences: StateFlow<UserPreferences> = preferencesRepository.preferencesFlow
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = UserPreferences()
        )

    init {
        viewModelScope.launch {
            val initialPrefs = preferencesRepository.preferencesFlow.first()
            if (initialPrefs.autoVerifyOnLaunch) {
                backend.verifyRootStatus()
            }
        }
    }

    fun connectBackend() {
        viewModelScope.launch {
            backend.connect()
        }
    }

    fun disconnectBackend() {
        viewModelScope.launch {
            backend.disconnect()
        }
    }

    fun requestTemporaryRoot() {
        viewModelScope.launch {
            backend.requestTemporaryRoot()
        }
    }

    fun revokeTemporaryRoot() {
        viewModelScope.launch {
            backend.revokeTemporaryRoot()
        }
    }

    fun verifyRootStatus() {
        viewModelScope.launch {
            backend.verifyRootStatus()
        }
    }

    fun clearDiagnostics() {
        backend.clearDiagnostics()
    }

    fun setThemeMode(mode: ThemeMode) {
        viewModelScope.launch {
            preferencesRepository.setThemeMode(mode)
        }
    }

    fun setAutoVerifyOnLaunch(enabled: Boolean) {
        viewModelScope.launch {
            preferencesRepository.setAutoVerifyOnLaunch(enabled)
        }
    }

    fun setDiagnosticLoggingEnabled(enabled: Boolean) {
        viewModelScope.launch {
            preferencesRepository.setDiagnosticLoggingEnabled(enabled)
        }
    }

    fun setStartOnBootPreference(enabled: Boolean) {
        viewModelScope.launch {
            preferencesRepository.setStartOnBootPreference(enabled)
        }
    }

    class Factory(
        private val backend: TempSuBackend,
        private val preferencesRepository: PreferencesRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(TempSuViewModel::class.java)) {
                return TempSuViewModel(backend, preferencesRepository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }
    }
}

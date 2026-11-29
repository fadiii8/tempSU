package dev.whoisfadi.tempsu.ui.screens.diagnostics

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import dev.whoisfadi.tempsu.data.model.DiagnosticCheckResult
import dev.whoisfadi.tempsu.data.model.DiagnosticLogEntry
import dev.whoisfadi.tempsu.data.repository.RootSessionRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class DiagnosticsUiState(
    val checks: List<DiagnosticCheckResult> = emptyList(),
    val logs: List<DiagnosticLogEntry> = emptyList(),
    val isRunning: Boolean = false
)

class DiagnosticsViewModel(
    private val rootSessionRepository: RootSessionRepository
) : ViewModel() {

    private val _isRunning = MutableStateFlow(false)

    val uiState: StateFlow<DiagnosticsUiState> = combine(
        rootSessionRepository.diagnosticChecks,
        rootSessionRepository.diagnosticLogs,
        _isRunning
    ) { checks, logs, running ->
        DiagnosticsUiState(
            checks = checks,
            logs = logs,
            isRunning = running
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = DiagnosticsUiState(
            checks = rootSessionRepository.diagnosticChecks.value,
            logs = rootSessionRepository.diagnosticLogs.value
        )
    )

    init {
        if (rootSessionRepository.diagnosticChecks.value.isEmpty()) {
            runDiagnostics()
        }
    }

    fun runDiagnostics() {
        if (_isRunning.value) return
        viewModelScope.launch {
            _isRunning.value = true
            try {
                rootSessionRepository.runDiagnostics()
            } finally {
                _isRunning.value = false
            }
        }
    }

    class Factory(
        private val rootSessionRepository: RootSessionRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return DiagnosticsViewModel(rootSessionRepository) as T
        }
    }
}

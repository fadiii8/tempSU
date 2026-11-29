package dev.whoisfadi.tempsu.diagnostics

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import dev.whoisfadi.tempsu.core.device.DeviceInfoProvider
import dev.whoisfadi.tempsu.core.model.DeviceInfo
import dev.whoisfadi.tempsu.data.repository.DiagnosticsRepository
import dev.whoisfadi.tempsu.data.repository.RootSessionRepository
import dev.whoisfadi.tempsu.domain.model.BackendConnectionState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class DiagnosticsUiState(
    val logs: List<DiagnosticLogEntry>,
    val selectedCategory: LogCategory?,
    val deviceInfo: DeviceInfo,
    val backendId: String,
    val backendName: String,
    val backendState: BackendConnectionState
)

class DiagnosticsViewModel(
    private val diagnosticsRepository: DiagnosticsRepository,
    private val sessionRepository: RootSessionRepository,
    deviceInfoProvider: DeviceInfoProvider
) : ViewModel() {

    private val deviceInfo = deviceInfoProvider.getDeviceInfo()
    private val _selectedCategory = MutableStateFlow<LogCategory?>(null)

    val uiState: StateFlow<DiagnosticsUiState> = combine(
        diagnosticsRepository.logs,
        _selectedCategory,
        sessionRepository.connectionState
    ) { logs, category, backendState ->
        val filtered = if (category == null) logs else logs.filter { it.category == category }
        DiagnosticsUiState(
            logs = filtered,
            selectedCategory = category,
            deviceInfo = deviceInfo,
            backendId = sessionRepository.getBackendId(),
            backendName = sessionRepository.getBackendDisplayName(),
            backendState = backendState
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = DiagnosticsUiState(
            logs = diagnosticsRepository.logs.value,
            selectedCategory = null,
            deviceInfo = deviceInfo,
            backendId = sessionRepository.getBackendId(),
            backendName = sessionRepository.getBackendDisplayName(),
            backendState = sessionRepository.connectionState.value
        )
    )

    fun selectCategory(category: LogCategory?) {
        _selectedCategory.value = category
    }

    fun runBackendDiagnosticCheck() {
        viewModelScope.launch {
            sessionRepository.refreshStatus()
        }
    }

    fun clearLogs() {
        diagnosticsRepository.clearLogs()
    }

    fun exportLogsText(): String = diagnosticsRepository.formatForExport()

    class Factory(
        private val diagnosticsRepository: DiagnosticsRepository,
        private val sessionRepository: RootSessionRepository,
        private val deviceInfoProvider: DeviceInfoProvider
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return DiagnosticsViewModel(
                diagnosticsRepository,
                sessionRepository,
                deviceInfoProvider
            ) as T
        }
    }
}

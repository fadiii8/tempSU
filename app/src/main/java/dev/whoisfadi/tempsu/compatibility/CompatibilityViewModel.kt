package dev.whoisfadi.tempsu.compatibility

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import dev.whoisfadi.tempsu.core.device.DeviceInfoProvider
import dev.whoisfadi.tempsu.data.repository.DiagnosticsRepository
import dev.whoisfadi.tempsu.data.repository.RootSessionRepository
import dev.whoisfadi.tempsu.diagnostics.LogCategory
import dev.whoisfadi.tempsu.diagnostics.LogSeverity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class CompatibilityViewModel(
    private val deviceInfoProvider: DeviceInfoProvider,
    private val evaluator: CompatibilityEvaluator,
    private val sessionRepository: RootSessionRepository,
    private val diagnosticsRepository: DiagnosticsRepository
) : ViewModel() {

    val uiState: StateFlow<CompatibilitySummary> = sessionRepository.connectionState
        .map { backendState ->
            evaluator.evaluate(
                deviceInfo = deviceInfoProvider.getDeviceInfo(),
                backendState = backendState
            )
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = evaluator.evaluate(
                deviceInfo = deviceInfoProvider.getDeviceInfo(),
                backendState = sessionRepository.connectionState.value
            )
        )

    fun logCompatibilityRefresh() {
        diagnosticsRepository.log(
            LogSeverity.INFO,
            LogCategory.COMPATIBILITY,
            "Device compatibility snapshot refreshed (${uiState.value.deviceLabel})."
        )
    }

    class Factory(
        private val deviceInfoProvider: DeviceInfoProvider,
        private val evaluator: CompatibilityEvaluator,
        private val sessionRepository: RootSessionRepository,
        private val diagnosticsRepository: DiagnosticsRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return CompatibilityViewModel(
                deviceInfoProvider,
                evaluator,
                sessionRepository,
                diagnosticsRepository
            ) as T
        }
    }
}

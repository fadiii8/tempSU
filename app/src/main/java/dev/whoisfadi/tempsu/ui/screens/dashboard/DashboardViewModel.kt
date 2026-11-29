package dev.whoisfadi.tempsu.ui.screens.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import dev.whoisfadi.tempsu.data.model.CompatibilityReport
import dev.whoisfadi.tempsu.data.model.DeviceInfo
import dev.whoisfadi.tempsu.data.model.RootSessionState
import dev.whoisfadi.tempsu.data.repository.DeviceRepository
import dev.whoisfadi.tempsu.data.repository.RootSessionRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class DashboardUiState(
    val deviceInfo: DeviceInfo,
    val sessionState: RootSessionState,
    val compatibilityReport: CompatibilityReport,
    val lastActionNotice: String? = null,
    val showSessionSheet: Boolean = false
)

class DashboardViewModel(
    private val deviceRepository: DeviceRepository,
    private val rootSessionRepository: RootSessionRepository
) : ViewModel() {

    private val _deviceInfo = MutableStateFlow(deviceRepository.getDeviceInfo())
    private val _lastActionNotice = MutableStateFlow<String?>(null)
    private val _showSessionSheet = MutableStateFlow(false)

    val uiState: StateFlow<DashboardUiState> = combine(
        _deviceInfo,
        rootSessionRepository.sessionState,
        rootSessionRepository.compatibilityReport,
        _lastActionNotice,
        _showSessionSheet
    ) { device, session, compatibility, notice, showSheet ->
        DashboardUiState(
            deviceInfo = device,
            sessionState = session,
            compatibilityReport = compatibility,
            lastActionNotice = notice,
            showSessionSheet = showSheet
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = DashboardUiState(
            deviceInfo = _deviceInfo.value,
            sessionState = rootSessionRepository.sessionState.value,
            compatibilityReport = rootSessionRepository.compatibilityReport.value
        )
    )

    fun toggleDemoSession() {
        viewModelScope.launch {
            val result = rootSessionRepository.toggleDemoSession()
            _lastActionNotice.value = result.message
        }
    }

    fun openSessionSheet() {
        _showSessionSheet.value = true
    }

    fun dismissSessionSheet() {
        _showSessionSheet.value = false
    }

    fun clearNotice() {
        _lastActionNotice.value = null
    }

    class Factory(
        private val deviceRepository: DeviceRepository,
        private val rootSessionRepository: RootSessionRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return DashboardViewModel(deviceRepository, rootSessionRepository) as T
        }
    }
}

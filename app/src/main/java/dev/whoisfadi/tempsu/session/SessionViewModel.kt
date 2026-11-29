package dev.whoisfadi.tempsu.session

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import dev.whoisfadi.tempsu.core.device.DeviceInfoProvider
import dev.whoisfadi.tempsu.core.model.AppResult
import dev.whoisfadi.tempsu.core.model.DeviceInfo
import dev.whoisfadi.tempsu.data.repository.RootSessionRepository
import dev.whoisfadi.tempsu.domain.model.BackendCapability
import dev.whoisfadi.tempsu.domain.model.RootSessionInfo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class SessionUiState(
    val sessionInfo: RootSessionInfo,
    val deviceInfo: DeviceInfo,
    val capabilities: List<BackendCapability>,
    val bannerMessage: String? = null,
    val isRefreshing: Boolean = false
)

class SessionViewModel(
    private val repository: RootSessionRepository,
    deviceInfoProvider: DeviceInfoProvider
) : ViewModel() {

    private val deviceInfo = deviceInfoProvider.getDeviceInfo()
    private val capabilities = repository.getCapabilities()
    private val _bannerMessage = MutableStateFlow<String?>(null)
    private val _isRefreshing = MutableStateFlow(false)

    val uiState: StateFlow<SessionUiState> = combine(
        repository.sessionInfo,
        _bannerMessage,
        _isRefreshing
    ) { sessionInfo, banner, refreshing ->
        SessionUiState(
            sessionInfo = sessionInfo,
            deviceInfo = deviceInfo,
            capabilities = capabilities,
            bannerMessage = banner,
            isRefreshing = refreshing
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = SessionUiState(
            sessionInfo = repository.sessionInfo.value,
            deviceInfo = deviceInfo,
            capabilities = capabilities
        )
    )

    fun refreshStatus() {
        viewModelScope.launch {
            _isRefreshing.value = true
            when (val result = repository.refreshStatus()) {
                is AppResult.Success -> _bannerMessage.value = null
                is AppResult.Failure -> _bannerMessage.value = result.error.message
            }
            _isRefreshing.value = false
        }
    }

    fun startSession() {
        viewModelScope.launch {
            when (val result = repository.startSession()) {
                is AppResult.Success -> _bannerMessage.value = null
                is AppResult.Failure -> _bannerMessage.value = result.error.message
            }
        }
    }

    fun verifyRoot() {
        viewModelScope.launch {
            when (val result = repository.verifyRoot()) {
                is AppResult.Success -> _bannerMessage.value = null
                is AppResult.Failure -> _bannerMessage.value = result.error.message
            }
        }
    }

    fun endSession() {
        viewModelScope.launch {
            when (val result = repository.endSession()) {
                is AppResult.Success -> _bannerMessage.value = null
                is AppResult.Failure -> _bannerMessage.value = result.error.message
            }
        }
    }

    fun dismissBanner() {
        _bannerMessage.value = null
    }

    class Factory(
        private val repository: RootSessionRepository,
        private val deviceInfoProvider: DeviceInfoProvider
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return SessionViewModel(repository, deviceInfoProvider) as T
        }
    }
}

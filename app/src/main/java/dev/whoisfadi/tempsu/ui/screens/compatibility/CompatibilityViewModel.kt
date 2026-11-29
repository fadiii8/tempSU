package dev.whoisfadi.tempsu.ui.screens.compatibility

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import dev.whoisfadi.tempsu.data.model.CompatibilityReport
import dev.whoisfadi.tempsu.data.model.CompatibilityStatus
import dev.whoisfadi.tempsu.data.repository.RootSessionRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class CompatibilityUiState(
    val report: CompatibilityReport = CompatibilityReport(),
    val isChecking: Boolean = false
)

class CompatibilityViewModel(
    private val rootSessionRepository: RootSessionRepository
) : ViewModel() {

    private val _isChecking = MutableStateFlow(false)

    val uiState: StateFlow<CompatibilityUiState> = combine(
        rootSessionRepository.compatibilityReport,
        _isChecking
    ) { report, checking ->
        CompatibilityUiState(
            report = if (checking) report.copy(status = CompatibilityStatus.CHECKING) else report,
            isChecking = checking
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = CompatibilityUiState(report = rootSessionRepository.compatibilityReport.value)
    )

    fun runCheck() {
        if (_isChecking.value) return
        viewModelScope.launch {
            _isChecking.value = true
            try {
                rootSessionRepository.runCompatibilityCheck()
            } finally {
                _isChecking.value = false
            }
        }
    }

    class Factory(
        private val rootSessionRepository: RootSessionRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return CompatibilityViewModel(rootSessionRepository) as T
        }
    }
}

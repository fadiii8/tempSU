package dev.whoisfadi.tempsu.data.repository

import dev.whoisfadi.tempsu.core.model.AppResult
import dev.whoisfadi.tempsu.diagnostics.LogCategory
import dev.whoisfadi.tempsu.diagnostics.LogSeverity
import dev.whoisfadi.tempsu.domain.backend.RootBackend
import dev.whoisfadi.tempsu.domain.model.BackendCapability
import dev.whoisfadi.tempsu.domain.model.BackendConnectionState
import dev.whoisfadi.tempsu.domain.model.RootSessionInfo
import kotlinx.coroutines.flow.StateFlow

class RootSessionRepository(
    private val backend: RootBackend,
    private val diagnosticsRepository: DiagnosticsRepository
) {
    val connectionState: StateFlow<BackendConnectionState> = backend.connectionState
    val sessionInfo: StateFlow<RootSessionInfo> = backend.sessionInfo

    fun getBackendDisplayName(): String = backend.displayName
    fun getBackendId(): String = backend.backendId
    fun getCapabilities(): List<BackendCapability> = backend.getCapabilities()

    suspend fun refreshStatus(): AppResult<RootSessionInfo> {
        diagnosticsRepository.log(
            LogSeverity.INFO,
            LogCategory.BACKEND,
            "Checking backend connection and session status (${backend.backendId})..."
        )
        return when (val result = backend.checkStatus()) {
            is AppResult.Success -> {
                diagnosticsRepository.log(
                    LogSeverity.INFO,
                    LogCategory.SESSION,
                    "Status check complete: ${result.data.sessionState.label}"
                )
                result
            }
            is AppResult.Failure -> {
                diagnosticsRepository.log(
                    LogSeverity.ERROR,
                    LogCategory.BACKEND,
                    "Status check failed: ${result.error.message}"
                )
                result
            }
        }
    }

    suspend fun startSession(): AppResult<RootSessionInfo> {
        diagnosticsRepository.log(
            LogSeverity.WARNING,
            LogCategory.SESSION,
            "Start session requested."
        )
        val result = backend.startSession()
        if (result is AppResult.Failure) {
            diagnosticsRepository.log(
                LogSeverity.WARNING,
                LogCategory.BACKEND,
                "Start session blocked: ${result.error.message}"
            )
        }
        return result
    }

    suspend fun verifyRoot(): AppResult<RootSessionInfo> {
        diagnosticsRepository.log(
            LogSeverity.INFO,
            LogCategory.SESSION,
            "Root verification requested."
        )
        val result = backend.verifyRoot()
        if (result is AppResult.Failure) {
            diagnosticsRepository.log(
                LogSeverity.WARNING,
                LogCategory.BACKEND,
                "Root verification blocked: ${result.error.message}"
            )
        }
        return result
    }

    suspend fun endSession(): AppResult<RootSessionInfo> {
        diagnosticsRepository.log(
            LogSeverity.INFO,
            LogCategory.SESSION,
            "End session requested."
        )
        val result = backend.endSession()
        if (result is AppResult.Failure) {
            diagnosticsRepository.log(
                LogSeverity.WARNING,
                LogCategory.BACKEND,
                "End session blocked: ${result.error.message}"
            )
        }
        return result
    }
}

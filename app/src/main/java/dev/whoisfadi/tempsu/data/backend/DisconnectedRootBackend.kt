package dev.whoisfadi.tempsu.data.backend

import dev.whoisfadi.tempsu.core.model.AppError
import dev.whoisfadi.tempsu.core.model.AppResult
import dev.whoisfadi.tempsu.domain.backend.RootBackend
import dev.whoisfadi.tempsu.domain.model.BackendCapability
import dev.whoisfadi.tempsu.domain.model.BackendConnectionState
import dev.whoisfadi.tempsu.domain.model.RootSessionInfo
import dev.whoisfadi.tempsu.domain.model.RootSessionState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Safe placeholder RootBackend implementation used until an independently developed
 * and authorized root provider is bound. Never simulates root access.
 */
class DisconnectedRootBackend : RootBackend {

    override val backendId: String = "disconnected-placeholder"
    override val displayName: String = "No Backend Attached"

    private val _connectionState = MutableStateFlow(BackendConnectionState.DISCONNECTED)
    override val connectionState: StateFlow<BackendConnectionState> = _connectionState.asStateFlow()

    private val _sessionInfo = MutableStateFlow(
        RootSessionInfo(
            sessionId = "NONE",
            sessionState = RootSessionState.BACKEND_NOT_CONNECTED,
            backendState = BackendConnectionState.DISCONNECTED,
            backendName = displayName,
            providerVersion = null,
            suManagerLabel = "Unbound",
            isEphemeral = true,
            clearedOnReboot = true,
            lastCheckedAtMillis = null,
            lastVerifiedAtMillis = null,
            statusDetail = "BACKEND NOT CONNECTED — Attach an authorized RootBackend provider to manage temporary root sessions."
        )
    )
    override val sessionInfo: StateFlow<RootSessionInfo> = _sessionInfo.asStateFlow()

    override suspend fun checkStatus(): AppResult<RootSessionInfo> {
        val now = System.currentTimeMillis()
        val updated = _sessionInfo.value.copy(
            sessionState = RootSessionState.BACKEND_NOT_CONNECTED,
            backendState = BackendConnectionState.DISCONNECTED,
            lastCheckedAtMillis = now,
            lastVerifiedAtMillis = null,
            statusDetail = "BACKEND NOT CONNECTED — Status check completed; no authorized backend service is registered."
        )
        _sessionInfo.value = updated
        return AppResult.Success(updated)
    }

    override suspend fun startSession(): AppResult<RootSessionInfo> {
        return AppResult.Failure(
            AppError.BackendNotConnected(
                "Cannot start a temporary root session while BACKEND NOT CONNECTED."
            )
        )
    }

    override suspend fun verifyRoot(): AppResult<RootSessionInfo> {
        return AppResult.Failure(
            AppError.BackendNotConnected(
                "Cannot verify root access while BACKEND NOT CONNECTED."
            )
        )
    }

    override suspend fun endSession(): AppResult<RootSessionInfo> {
        return AppResult.Failure(
            AppError.BackendNotConnected(
                "No active backend session to end."
            )
        )
    }

    override fun getCapabilities(): List<BackendCapability> = listOf(
        BackendCapability(
            id = "ephemeral_session",
            title = "Ephemeral Root Session",
            description = "Start and terminate a boot-scoped temporary root session.",
            isAvailable = false,
            requiresBackend = true
        ),
        BackendCapability(
            id = "root_verification",
            title = "Authorized Root Verification",
            description = "Cryptographically or service-verified superuser confirmation.",
            isAvailable = false,
            requiresBackend = true
        ),
        BackendCapability(
            id = "su_manager_binding",
            title = "SU Manager Binding",
            description = "Bind an installed superuser manager to the active session.",
            isAvailable = false,
            requiresBackend = true
        ),
        BackendCapability(
            id = "module_safe_toggle",
            title = "Session Module Safe-Mode",
            description = "Disable modules before session initialization if needed.",
            isAvailable = false,
            requiresBackend = true
        )
    )
}

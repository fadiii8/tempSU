package dev.whoisfadi.tempsu.domain.backend

import dev.whoisfadi.tempsu.core.model.AppResult
import dev.whoisfadi.tempsu.domain.model.BackendCapability
import dev.whoisfadi.tempsu.domain.model.BackendConnectionState
import dev.whoisfadi.tempsu.domain.model.RootSessionInfo
import kotlinx.coroutines.flow.StateFlow

/**
 * Clean abstraction for an independently developed and authorized temporary-root provider.
 * Implementations must never embed exploit payloads or unverified privilege escalation.
 */
interface RootBackend {
    val backendId: String
    val displayName: String
    val connectionState: StateFlow<BackendConnectionState>
    val sessionInfo: StateFlow<RootSessionInfo>

    suspend fun checkStatus(): AppResult<RootSessionInfo>
    suspend fun startSession(): AppResult<RootSessionInfo>
    suspend fun verifyRoot(): AppResult<RootSessionInfo>
    suspend fun endSession(): AppResult<RootSessionInfo>
    fun getCapabilities(): List<BackendCapability>
}

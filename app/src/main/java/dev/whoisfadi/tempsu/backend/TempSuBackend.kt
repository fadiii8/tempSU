package dev.whoisfadi.tempsu.backend

import kotlinx.coroutines.flow.StateFlow

/**
 * Clean abstraction for an independently developed, authorized temporary-root backend.
 *
 * Implementations must:
 * 1. Accurately report [BackendConnectionState] and [RootVerificationState].
 * 2. Never simulate or fabricate root verification.
 * 3. Surface clear, actionable status and error messages to the UI layer.
 */
interface TempSuBackend {
    val state: StateFlow<TempSuSessionState>
    val diagnostics: StateFlow<List<BackendDiagnosticEntry>>

    suspend fun connect()
    suspend fun disconnect()
    suspend fun requestTemporaryRoot()
    suspend fun revokeTemporaryRoot()
    suspend fun verifyRootStatus()
    fun clearDiagnostics()
}

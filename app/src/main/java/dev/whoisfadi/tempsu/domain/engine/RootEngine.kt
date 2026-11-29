package dev.whoisfadi.tempsu.domain.engine

import dev.whoisfadi.tempsu.data.model.CompatibilityReport
import dev.whoisfadi.tempsu.data.model.DeviceInfo
import dev.whoisfadi.tempsu.data.model.DiagnosticCheckResult
import dev.whoisfadi.tempsu.data.model.DiagnosticLogEntry
import dev.whoisfadi.tempsu.data.model.RootSessionState
import kotlinx.coroutines.flow.Flow

data class RootEngineDescriptor(
    val id: String,
    val displayName: String,
    val version: String,
    val isDemoMode: Boolean,
    val backendConnected: Boolean,
    val capabilities: List<String>
)

sealed class RootActionResult(val message: String) {
    class DemoSimulated(message: String) : RootActionResult(message)
    class BackendUnavailable(message: String) : RootActionResult(message)
    class Success(message: String) : RootActionResult(message)
}

/**
 * Abstraction layer for temporary-root engine integration.
 *
 * A separately developed, authorized backend can implement this interface
 * without modifying the UI, ViewModels, or repositories.
 */
interface RootEngine {
    val descriptor: RootEngineDescriptor

    fun observeSessionState(): Flow<RootSessionState>

    suspend fun checkCompatibility(deviceInfo: DeviceInfo): CompatibilityReport

    suspend fun requestTemporarySession(): RootActionResult

    suspend fun terminateSession(): RootActionResult

    suspend fun runDiagnostics(deviceInfo: DeviceInfo): Pair<List<DiagnosticCheckResult>, List<DiagnosticLogEntry>>
}

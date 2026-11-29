package dev.whoisfadi.tempsu.backend

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * Default safe reference implementation of [TempSuBackend].
 *
 * This implementation intentionally contains no privilege-escalation logic,
 * no kernel/exploit code, and no simulated root access. When no external
 * authorized backend is bound, it remains disconnected and reports that
 * root is not verified.
 */
class DefaultStubBackend : TempSuBackend {

    private val _state = MutableStateFlow(
        TempSuSessionState(
            connectionState = BackendConnectionState.DISCONNECTED,
            rootState = RootVerificationState.NOT_VERIFIED,
            backendName = null,
            backendVersion = null,
            statusMessage = "Backend disconnected. Attach an authorized backend to manage temporary-root sessions.",
            errorMessage = null
        )
    )
    override val state: StateFlow<TempSuSessionState> = _state.asStateFlow()

    private val _diagnostics = MutableStateFlow<List<BackendDiagnosticEntry>>(emptyList())
    override val diagnostics: StateFlow<List<BackendDiagnosticEntry>> = _diagnostics.asStateFlow()

    override suspend fun connect() {
        if (_state.value.isBusy) return
        _state.update {
            it.copy(
                connectionState = BackendConnectionState.CONNECTING,
                statusMessage = "Checking for an authorized tempSU backend...",
                errorMessage = null,
                isBusy = true
            )
        }
        appendLog(DiagnosticLevel.INFO, "Attempting to bind authorized tempSU backend.")
        delay(250L)

        _state.update {
            it.copy(
                connectionState = BackendConnectionState.DISCONNECTED,
                rootState = RootVerificationState.NOT_VERIFIED,
                backendName = null,
                backendVersion = null,
                statusMessage = "Backend disconnected.",
                errorMessage = "No authorized backend service is installed or configured in this build.",
                isBusy = false
            )
        }
        appendLog(DiagnosticLevel.WARN, "No authorized backend service found; remaining disconnected.")
    }

    override suspend fun disconnect() {
        _state.update {
            it.copy(
                connectionState = BackendConnectionState.DISCONNECTED,
                rootState = RootVerificationState.NOT_VERIFIED,
                backendName = null,
                backendVersion = null,
                sessionStartedAtEpochMs = null,
                statusMessage = "Backend disconnected.",
                errorMessage = null,
                isBusy = false
            )
        }
        appendLog(DiagnosticLevel.INFO, "Backend disconnected.")
    }

    override suspend fun requestTemporaryRoot() {
        if (_state.value.isBusy) return
        if (_state.value.connectionState != BackendConnectionState.CONNECTED) {
            _state.update {
                it.copy(
                    rootState = RootVerificationState.NOT_VERIFIED,
                    errorMessage = "Cannot request temporary root while backend is disconnected."
                )
            }
            appendLog(DiagnosticLevel.ERROR, "Temporary root request blocked: backend disconnected.")
            return
        }

        _state.update {
            it.copy(
                rootState = RootVerificationState.VERIFYING,
                statusMessage = "Verifying temporary-root session...",
                errorMessage = null,
                isBusy = true
            )
        }
        delay(200L)
        _state.update {
            it.copy(
                rootState = RootVerificationState.VERIFICATION_FAILED,
                statusMessage = "Root not verified.",
                errorMessage = "Authorized backend did not confirm elevated privileges.",
                isBusy = false
            )
        }
    }

    override suspend fun revokeTemporaryRoot() {
        _state.update {
            it.copy(
                rootState = RootVerificationState.NOT_VERIFIED,
                sessionStartedAtEpochMs = null,
                statusMessage = if (it.connectionState == BackendConnectionState.CONNECTED) {
                    "Backend connected. Temporary-root session inactive."
                } else {
                    "Backend disconnected. No active temporary-root session."
                },
                errorMessage = null,
                isBusy = false
            )
        }
        appendLog(DiagnosticLevel.INFO, "Temporary-root session state reset to NOT_VERIFIED.")
    }

    override suspend fun verifyRootStatus() {
        if (_state.value.isBusy) return
        if (_state.value.connectionState != BackendConnectionState.CONNECTED) {
            _state.update {
                it.copy(
                    rootState = RootVerificationState.NOT_VERIFIED,
                    statusMessage = "Backend disconnected. Root status cannot be verified.",
                    errorMessage = "Connect an authorized backend before verifying root status."
                )
            }
            appendLog(DiagnosticLevel.WARN, "Verification skipped: backend disconnected.")
            return
        }

        _state.update {
            it.copy(
                rootState = RootVerificationState.VERIFYING,
                statusMessage = "Verifying root status...",
                errorMessage = null,
                isBusy = true
            )
        }
        delay(180L)
        _state.update {
            it.copy(
                rootState = RootVerificationState.NOT_VERIFIED,
                statusMessage = "Root not verified.",
                errorMessage = null,
                isBusy = false
            )
        }
        appendLog(DiagnosticLevel.INFO, "Verification completed: root not verified.")
    }

    override fun clearDiagnostics() {
        _diagnostics.value = emptyList()
    }

    private fun appendLog(level: DiagnosticLevel, message: String) {
        val entry = BackendDiagnosticEntry(
            timestampEpochMs = System.currentTimeMillis(),
            level = level,
            message = message
        )
        _diagnostics.update { current ->
            (current + entry).takeLast(50)
        }
    }
}

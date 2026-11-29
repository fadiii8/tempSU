package dev.whoisfadi.tempsu.backend

/**
 * Connection state between the tempSU UI and an independently developed,
 * authorized backend provider.
 */
enum class BackendConnectionState {
    DISCONNECTED,
    CONNECTING,
    CONNECTED
}

/**
 * Verification state of the temporary-root session.
 * tempSU must never report [VERIFIED_AUTHORIZED] without genuine verification
 * from an authorized backend.
 */
enum class RootVerificationState {
    NOT_VERIFIED,
    VERIFYING,
    VERIFIED_AUTHORIZED,
    VERIFICATION_FAILED
}

enum class DiagnosticLevel {
    INFO,
    WARN,
    ERROR
}

data class BackendDiagnosticEntry(
    val timestampEpochMs: Long,
    val level: DiagnosticLevel,
    val message: String
)

data class TempSuSessionState(
    val connectionState: BackendConnectionState = BackendConnectionState.DISCONNECTED,
    val rootState: RootVerificationState = RootVerificationState.NOT_VERIFIED,
    val backendName: String? = null,
    val backendVersion: String? = null,
    val sessionStartedAtEpochMs: Long? = null,
    val statusMessage: String = "Backend disconnected. No active temporary-root session.",
    val errorMessage: String? = null,
    val isBusy: Boolean = false
)

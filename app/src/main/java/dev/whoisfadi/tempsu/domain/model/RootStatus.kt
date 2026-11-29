package dev.whoisfadi.tempsu.domain.model

enum class BackendConnectionState(val label: String) {
    DISCONNECTED("BACKEND NOT CONNECTED"),
    CONNECTING("CONNECTING"),
    CONNECTED("BACKEND CONNECTED"),
    ERROR("BACKEND ERROR")
}

enum class RootSessionState(val label: String, val description: String) {
    BACKEND_NOT_CONNECTED(
        label = "BACKEND NOT CONNECTED",
        description = "No authorized root backend provider is attached. Temporary-root actions remain disabled."
    ),
    NOT_CHECKED(
        label = "NOT CHECKED",
        description = "Backend is available, but session verification has not been executed yet."
    ),
    NOT_HOOKED(
        label = "NOT HOOKED",
        description = "No ephemeral hook or session handle is active in the current boot."
    ),
    HOOKED_ROOT_NOT_CONFIRMED(
        label = "HOOKED — ROOT NOT CONFIRMED",
        description = "A backend hook was reported, but elevated root privileges have not been verified."
    ),
    ROOTED_VERIFIED(
        label = "ROOTED — ONLY WHEN VERIFIED BY AN AUTHORIZED BACKEND",
        description = "An authorized backend has verified an active ephemeral root session for this boot."
    ),
    SESSION_ENDED(
        label = "SESSION ENDED",
        description = "The temporary-root session has ended. A clean reboot restores the unprivileged state."
    )
}

data class RootSessionInfo(
    val sessionId: String,
    val sessionState: RootSessionState,
    val backendState: BackendConnectionState,
    val backendName: String,
    val providerVersion: String?,
    val suManagerLabel: String,
    val isEphemeral: Boolean = true,
    val clearedOnReboot: Boolean = true,
    val lastCheckedAtMillis: Long? = null,
    val lastVerifiedAtMillis: Long? = null,
    val statusDetail: String
)

data class BackendCapability(
    val id: String,
    val title: String,
    val description: String,
    val isAvailable: Boolean,
    val requiresBackend: Boolean = true
)

package dev.whoisfadi.tempsu.data.model

enum class RootSessionStatus(val label: String) {
    UNAVAILABLE_DEMO("Backend Unavailable (Demo)"),
    INACTIVE("Inactive (Demo Mode)"),
    CHECKING("Checking (Demo)"),
    DEMO_ACTIVE("Demo Session Active")
}

data class RootSessionState(
    val status: RootSessionStatus = RootSessionStatus.INACTIVE,
    val isDemoMode: Boolean = true,
    val backendConnected: Boolean = false,
    val sessionDurationSeconds: Long = 0L,
    val engineName: String = "DemoRootEngine",
    val engineVersion: String = "1.0.0-demo",
    val statusMessage: String = "No root backend connected. Demonstration mode active.",
    val selectedSuManager: String = "None (Demo Placeholder)"
)

enum class CompatibilityStatus(val label: String) {
    NOT_CHECKED("Not Checked"),
    CHECKING("Analyzing..."),
    DEMO_COMPATIBLE("Simulated Compatible (Demo)"),
    BACKEND_UNAVAILABLE("Backend Unavailable")
}

data class CompatibilityCheckItem(
    val id: String,
    val title: String,
    val detail: String,
    val passed: Boolean,
    val isSimulated: Boolean = true
)

data class CompatibilityReport(
    val status: CompatibilityStatus = CompatibilityStatus.NOT_CHECKED,
    val summary: String = "Run a compatibility check to inspect device readiness and engine interface status.",
    val items: List<CompatibilityCheckItem> = emptyList(),
    val lastCheckedFormatted: String? = null
)

enum class DiagnosticSeverity(val tag: String) {
    INFO("INFO"),
    DEMO("DEMO"),
    WARN("WARN"),
    ERROR("ERR")
}

data class DiagnosticLogEntry(
    val id: Long,
    val timestamp: String,
    val severity: DiagnosticSeverity,
    val component: String,
    val message: String
)

data class DiagnosticCheckResult(
    val name: String,
    val value: String,
    val statusLabel: String,
    val healthy: Boolean
)

enum class ThemeMode(val label: String) {
    DARK("Dark (Default)"),
    LIGHT("Light"),
    SYSTEM("Follow System")
}

data class AppSettings(
    val themeMode: ThemeMode = ThemeMode.DARK,
    val dynamicColorEnabled: Boolean = true,
    val showDemoBanner: Boolean = true,
    val verboseDiagnostics: Boolean = true
)

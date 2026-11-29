package dev.whoisfadi.tempsu.diagnostics

enum class LogSeverity(val label: String) {
    INFO("INFO"),
    WARNING("WARN"),
    ERROR("ERROR")
}

enum class LogCategory(val label: String) {
    BACKEND("Backend"),
    SESSION("Session"),
    COMPATIBILITY("Compatibility"),
    SYSTEM("System")
}

data class DiagnosticLogEntry(
    val id: Long,
    val timestampMillis: Long,
    val severity: LogSeverity,
    val category: LogCategory,
    val message: String
)

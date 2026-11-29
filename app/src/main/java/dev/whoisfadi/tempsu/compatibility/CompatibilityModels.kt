package dev.whoisfadi.tempsu.compatibility

enum class CompatibilityStatus(val label: String) {
    SUPPORTED("SUPPORTED"),
    ADVISORY("ADVISORY"),
    REQUIRES_BACKEND("REQUIRES BACKEND"),
    UNSUPPORTED("UNSUPPORTED")
}

data class CompatibilityCheckItem(
    val id: String,
    val title: String,
    val detail: String,
    val observedValue: String,
    val status: CompatibilityStatus
)

data class CompatibilitySummary(
    val deviceLabel: String,
    val androidReleaseLabel: String,
    val kernelVersion: String,
    val abiSummary: String,
    val overallSummary: String,
    val checks: List<CompatibilityCheckItem>
)

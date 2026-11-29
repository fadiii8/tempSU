package dev.whoisfadi.tempsu.data.repository

import dev.whoisfadi.tempsu.core.util.TimeFormatter
import dev.whoisfadi.tempsu.diagnostics.DiagnosticLogEntry
import dev.whoisfadi.tempsu.diagnostics.LogCategory
import dev.whoisfadi.tempsu.diagnostics.LogSeverity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.concurrent.atomic.AtomicLong

class DiagnosticsRepository {
    private val nextId = AtomicLong(1L)
    private val _logs = MutableStateFlow<List<DiagnosticLogEntry>>(emptyList())
    val logs: StateFlow<List<DiagnosticLogEntry>> = _logs.asStateFlow()

    fun log(
        severity: LogSeverity,
        category: LogCategory,
        message: String
    ) {
        val entry = DiagnosticLogEntry(
            id = nextId.getAndIncrement(),
            timestampMillis = System.currentTimeMillis(),
            severity = severity,
            category = category,
            message = message
        )
        _logs.update { current ->
            (listOf(entry) + current).take(250)
        }
    }

    fun clearLogs() {
        _logs.value = emptyList()
        log(LogSeverity.INFO, LogCategory.SYSTEM, "Diagnostic log buffer cleared.")
    }

    fun formatForExport(): String {
        val entries = _logs.value.asReversed()
        if (entries.isEmpty()) return "tempSU Diagnostics Log — No entries recorded."
        return buildString {
            appendLine("=== tempSU Diagnostics Log ===")
            entries.forEach { entry ->
                val ts = TimeFormatter.formatDateTime(entry.timestampMillis)
                appendLine("[$ts] [${entry.severity.label}] [${entry.category.label}] ${entry.message}")
            }
        }
    }
}

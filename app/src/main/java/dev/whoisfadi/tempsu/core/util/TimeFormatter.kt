package dev.whoisfadi.tempsu.core.util

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object TimeFormatter {
    private val dateTimeFormat = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US)
    private val timeOnlyFormat = SimpleDateFormat("HH:mm:ss", Locale.US)

    fun formatDateTime(epochMillis: Long?): String {
        if (epochMillis == null || epochMillis <= 0L) return "Never"
        return synchronized(dateTimeFormat) {
            dateTimeFormat.format(Date(epochMillis))
        }
    }

    fun formatTimeOnly(epochMillis: Long?): String {
        if (epochMillis == null || epochMillis <= 0L) return "—"
        return synchronized(timeOnlyFormat) {
            timeOnlyFormat.format(Date(epochMillis))
        }
    }
}

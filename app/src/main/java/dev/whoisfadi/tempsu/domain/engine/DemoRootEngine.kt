package dev.whoisfadi.tempsu.domain.engine

import dev.whoisfadi.tempsu.data.model.CompatibilityCheckItem
import dev.whoisfadi.tempsu.data.model.CompatibilityReport
import dev.whoisfadi.tempsu.data.model.CompatibilityStatus
import dev.whoisfadi.tempsu.data.model.DeviceInfo
import dev.whoisfadi.tempsu.data.model.DiagnosticCheckResult
import dev.whoisfadi.tempsu.data.model.DiagnosticLogEntry
import dev.whoisfadi.tempsu.data.model.DiagnosticSeverity
import dev.whoisfadi.tempsu.data.model.RootSessionState
import dev.whoisfadi.tempsu.data.model.RootSessionStatus
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Safe demonstration implementation of [RootEngine].
 *
 * Does not perform privilege escalation, exploit execution, or security bypasses.
 * All privileged actions clearly report Demonstration Mode / Backend Unavailable.
 */
class DemoRootEngine : RootEngine {

    override val descriptor = RootEngineDescriptor(
        id = "demo-engine",
        displayName = "DemoRootEngine",
        version = "1.0.0-demo",
        isDemoMode = true,
        backendConnected = false,
        capabilities = listOf(
            "UI State Simulation",
            "Non-Privileged Device Inspection",
            "Interface Readiness Checks"
        )
    )

    private val _sessionState = MutableStateFlow(
        RootSessionState(
            status = RootSessionStatus.INACTIVE,
            isDemoMode = true,
            backendConnected = false,
            sessionDurationSeconds = 0L,
            engineName = descriptor.displayName,
            engineVersion = descriptor.version,
            statusMessage = "Backend unavailable. Running in clearly labelled Demonstration Mode.",
            selectedSuManager = "Demo Placeholder (No Backend)"
        )
    )

    override fun observeSessionState(): Flow<RootSessionState> = _sessionState.asStateFlow()

    override suspend fun checkCompatibility(deviceInfo: DeviceInfo): CompatibilityReport {
        delay(550)
        val has64Bit = deviceInfo.supportedAbis.any { it.contains("64") }
        val apiSupported = deviceInfo.apiLevel >= 26
        val items = listOf(
            CompatibilityCheckItem(
                id = "abi",
                title = "CPU Architecture (${deviceInfo.primaryAbi})",
                detail = if (has64Bit) "64-bit ABI detected (${deviceInfo.supportedAbis.joinToString()})"
                else "32-bit ABI detected (${deviceInfo.supportedAbis.joinToString()})",
                passed = has64Bit,
                isSimulated = false
            ),
            CompatibilityCheckItem(
                id = "sdk",
                title = "Android API Level (${deviceInfo.apiLevel})",
                detail = "Android ${deviceInfo.androidVersion} meets minimum API 26 requirement.",
                passed = apiSupported,
                isSimulated = false
            ),
            CompatibilityCheckItem(
                id = "kernel",
                title = "Kernel String Readable",
                detail = "Kernel: ${deviceInfo.kernelVersion}",
                passed = deviceInfo.kernelVersion.isNotBlank(),
                isSimulated = false
            ),
            CompatibilityCheckItem(
                id = "backend",
                title = "Authorized Root Backend",
                detail = "No backend module attached. Privilege elevation is unavailable in Demo Mode.",
                passed = false,
                isSimulated = true
            )
        )

        return CompatibilityReport(
            status = CompatibilityStatus.DEMO_COMPATIBLE,
            summary = "Device hardware & OS telemetry verified. Root backend is not connected (Demonstration Mode).",
            items = items,
            lastCheckedFormatted = currentTimestamp()
        )
    }

    override suspend fun requestTemporarySession(): RootActionResult {
        _sessionState.update {
            it.copy(
                status = RootSessionStatus.CHECKING,
                statusMessage = "Checking RootEngine backend availability..."
            )
        }
        delay(600)
        _sessionState.update {
            it.copy(
                status = RootSessionStatus.DEMO_ACTIVE,
                isDemoMode = true,
                backendConnected = false,
                sessionDurationSeconds = 0L,
                statusMessage = "Demo session active (simulated only — no root privileges granted)."
            )
        }
        return RootActionResult.DemoSimulated(
            "Root backend unavailable. Started simulated Demonstration Mode session."
        )
    }

    override suspend fun terminateSession(): RootActionResult {
        delay(250)
        _sessionState.update {
            it.copy(
                status = RootSessionStatus.INACTIVE,
                sessionDurationSeconds = 0L,
                statusMessage = "Demo session stopped. Backend unavailable."
            )
        }
        return RootActionResult.BackendUnavailable(
            "Demonstration session ended. No privileged state was modified."
        )
    }

    override suspend fun runDiagnostics(
        deviceInfo: DeviceInfo
    ): Pair<List<DiagnosticCheckResult>, List<DiagnosticLogEntry>> {
        delay(450)
        val checks = listOf(
            DiagnosticCheckResult(
                name = "RootEngine Interface",
                value = descriptor.displayName,
                statusLabel = "Demo Mode",
                healthy = true
            ),
            DiagnosticCheckResult(
                name = "Backend IPC Channel",
                value = "Not Connected",
                statusLabel = "Unavailable",
                healthy = false
            ),
            DiagnosticCheckResult(
                name = "Device Telemetry",
                value = "${deviceInfo.displayModel} (API ${deviceInfo.apiLevel})",
                statusLabel = "Verified",
                healthy = true
            ),
            DiagnosticCheckResult(
                name = "Memory Headroom",
                value = "${deviceInfo.availableRamMb} MB / ${deviceInfo.totalRamMb} MB",
                statusLabel = "Normal",
                healthy = true
            )
        )

        val now = currentTimestamp()
        val logs = listOf(
            DiagnosticLogEntry(
                id = 1L,
                timestamp = now,
                severity = DiagnosticSeverity.INFO,
                component = "DeviceRepo",
                message = "Loaded device profile: ${deviceInfo.displayModel}, Android ${deviceInfo.androidVersion}"
            ),
            DiagnosticLogEntry(
                id = 2L,
                timestamp = now,
                severity = DiagnosticSeverity.INFO,
                component = "KernelProbe",
                message = "Kernel version: ${deviceInfo.kernelVersion}"
            ),
            DiagnosticLogEntry(
                id = 3L,
                timestamp = now,
                severity = DiagnosticSeverity.DEMO,
                component = "DemoRootEngine",
                message = "Engine initialized in Demonstration Mode (${descriptor.version})."
            ),
            DiagnosticLogEntry(
                id = 4L,
                timestamp = now,
                severity = DiagnosticSeverity.WARN,
                component = "BackendBridge",
                message = "Authorized root backend is not linked. Privileged operations disabled."
            )
        )

        return checks to logs
    }

    fun tickSessionDuration() {
        _sessionState.update { current ->
            if (current.status == RootSessionStatus.DEMO_ACTIVE) {
                current.copy(sessionDurationSeconds = current.sessionDurationSeconds + 1L)
            } else {
                current
            }
        }
    }

    private fun currentTimestamp(): String {
        return SimpleDateFormat("HH:mm:ss", Locale.US).format(Date())
    }
}

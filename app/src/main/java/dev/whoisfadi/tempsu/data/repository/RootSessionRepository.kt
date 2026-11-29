package dev.whoisfadi.tempsu.data.repository

import dev.whoisfadi.tempsu.data.model.CompatibilityReport
import dev.whoisfadi.tempsu.data.model.DeviceInfo
import dev.whoisfadi.tempsu.data.model.DiagnosticCheckResult
import dev.whoisfadi.tempsu.data.model.DiagnosticLogEntry
import dev.whoisfadi.tempsu.data.model.RootSessionState
import dev.whoisfadi.tempsu.data.model.RootSessionStatus
import dev.whoisfadi.tempsu.domain.engine.DemoRootEngine
import dev.whoisfadi.tempsu.domain.engine.RootActionResult
import dev.whoisfadi.tempsu.domain.engine.RootEngine
import dev.whoisfadi.tempsu.domain.engine.RootEngineDescriptor
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

class RootSessionRepository(
    private val rootEngine: RootEngine,
    private val deviceRepository: DeviceRepository
) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    private val _sessionState = MutableStateFlow(RootSessionState())
    val sessionState: StateFlow<RootSessionState> = _sessionState.asStateFlow()

    private val _compatibilityReport = MutableStateFlow(CompatibilityReport())
    val compatibilityReport: StateFlow<CompatibilityReport> = _compatibilityReport.asStateFlow()

    private val _diagnosticChecks = MutableStateFlow<List<DiagnosticCheckResult>>(emptyList())
    val diagnosticChecks: StateFlow<List<DiagnosticCheckResult>> = _diagnosticChecks.asStateFlow()

    private val _diagnosticLogs = MutableStateFlow<List<DiagnosticLogEntry>>(emptyList())
    val diagnosticLogs: StateFlow<List<DiagnosticLogEntry>> = _diagnosticLogs.asStateFlow()

    val engineDescriptor: RootEngineDescriptor
        get() = rootEngine.descriptor

    init {
        scope.launch {
            rootEngine.observeSessionState().collect { state ->
                _sessionState.value = state
            }
        }
        scope.launch {
            while (isActive) {
                delay(1000L)
                if (_sessionState.value.status == RootSessionStatus.DEMO_ACTIVE && rootEngine is DemoRootEngine) {
                    rootEngine.tickSessionDuration()
                }
            }
        }
    }

    suspend fun runCompatibilityCheck(): CompatibilityReport {
        val deviceInfo: DeviceInfo = deviceRepository.getDeviceInfo()
        val report = rootEngine.checkCompatibility(deviceInfo)
        _compatibilityReport.value = report
        return report
    }

    suspend fun toggleDemoSession(): RootActionResult {
        return if (_sessionState.value.status == RootSessionStatus.DEMO_ACTIVE) {
            rootEngine.terminateSession()
        } else {
            rootEngine.requestTemporarySession()
        }
    }

    suspend fun runDiagnostics() {
        val deviceInfo = deviceRepository.getDeviceInfo()
        val (checks, logs) = rootEngine.runDiagnostics(deviceInfo)
        _diagnosticChecks.value = checks
        _diagnosticLogs.value = logs
    }
}

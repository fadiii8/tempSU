package dev.whoisfadi.tempsu

import android.app.Application
import dev.whoisfadi.tempsu.compatibility.CompatibilityEvaluator
import dev.whoisfadi.tempsu.core.device.AndroidDeviceInfoProvider
import dev.whoisfadi.tempsu.core.device.DeviceInfoProvider
import dev.whoisfadi.tempsu.data.backend.DisconnectedRootBackend
import dev.whoisfadi.tempsu.data.repository.DiagnosticsRepository
import dev.whoisfadi.tempsu.data.repository.RootSessionRepository
import dev.whoisfadi.tempsu.data.repository.SettingsRepository
import dev.whoisfadi.tempsu.diagnostics.LogCategory
import dev.whoisfadi.tempsu.diagnostics.LogSeverity
import dev.whoisfadi.tempsu.domain.backend.RootBackend

class AppContainer(application: Application) {
    val deviceInfoProvider: DeviceInfoProvider = AndroidDeviceInfoProvider()
    val diagnosticsRepository: DiagnosticsRepository = DiagnosticsRepository()
    val rootBackend: RootBackend = DisconnectedRootBackend()
    val rootSessionRepository: RootSessionRepository = RootSessionRepository(
        backend = rootBackend,
        diagnosticsRepository = diagnosticsRepository
    )
    val compatibilityEvaluator: CompatibilityEvaluator = CompatibilityEvaluator()
    val settingsRepository: SettingsRepository = SettingsRepository(application)
}

class TempSuApplication : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
        container.diagnosticsRepository.log(
            LogSeverity.INFO,
            LogCategory.SYSTEM,
            "tempSU initialized (backend=${container.rootBackend.backendId})."
        )
    }
}

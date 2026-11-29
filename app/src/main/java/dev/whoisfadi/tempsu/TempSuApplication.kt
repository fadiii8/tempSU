package dev.whoisfadi.tempsu

import android.app.Application
<<<<<<< HEAD
import dev.whoisfadi.tempsu.backend.DefaultStubBackend
import dev.whoisfadi.tempsu.backend.TempSuBackend
import dev.whoisfadi.tempsu.data.PreferencesRepository

class AppContainer(application: Application) {
    val backend: TempSuBackend by lazy { DefaultStubBackend() }
    val preferencesRepository: PreferencesRepository by lazy {
        PreferencesRepository(application.applicationContext)
    }
=======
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
>>>>>>> 71bf46a1dc25c38d9e89c14e39e02f486b25cb8a
}

class TempSuApplication : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
<<<<<<< HEAD
=======
        container.diagnosticsRepository.log(
            LogSeverity.INFO,
            LogCategory.SYSTEM,
            "tempSU initialized (backend=${container.rootBackend.backendId})."
        )
>>>>>>> 71bf46a1dc25c38d9e89c14e39e02f486b25cb8a
    }
}

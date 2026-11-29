package dev.whoisfadi.tempsu

import android.app.Application
import dev.whoisfadi.tempsu.data.repository.DeviceRepository
import dev.whoisfadi.tempsu.data.repository.RootSessionRepository
import dev.whoisfadi.tempsu.data.repository.SettingsRepository
import dev.whoisfadi.tempsu.domain.engine.DemoRootEngine
import dev.whoisfadi.tempsu.domain.engine.RootEngine

class AppContainer(application: Application) {
    val deviceRepository: DeviceRepository by lazy {
        DeviceRepository(application.applicationContext)
    }

    val rootEngine: RootEngine by lazy {
        DemoRootEngine()
    }

    val rootSessionRepository: RootSessionRepository by lazy {
        RootSessionRepository(
            rootEngine = rootEngine,
            deviceRepository = deviceRepository
        )
    }

    val settingsRepository: SettingsRepository by lazy {
        SettingsRepository(application.applicationContext)
    }
}

class TempSuApplication : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}

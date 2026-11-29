package dev.whoisfadi.tempsu

import android.app.Application
import dev.whoisfadi.tempsu.backend.DefaultStubBackend
import dev.whoisfadi.tempsu.backend.TempSuBackend
import dev.whoisfadi.tempsu.data.PreferencesRepository

class AppContainer(application: Application) {
    val backend: TempSuBackend by lazy { DefaultStubBackend() }
    val preferencesRepository: PreferencesRepository by lazy {
        PreferencesRepository(application.applicationContext)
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

package dev.whoisfadi.tempsu

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
<<<<<<< HEAD
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import dev.whoisfadi.tempsu.ui.TempSuNavHost
import dev.whoisfadi.tempsu.ui.theme.TempSuTheme
import dev.whoisfadi.tempsu.ui.viewmodel.TempSuViewModel
=======
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import dev.whoisfadi.tempsu.compatibility.CompatibilityViewModel
import dev.whoisfadi.tempsu.diagnostics.DiagnosticsViewModel
import dev.whoisfadi.tempsu.screens.TempSuAppShell
import dev.whoisfadi.tempsu.session.SessionViewModel
import dev.whoisfadi.tempsu.settings.SettingsViewModel
import dev.whoisfadi.tempsu.ui.theme.TempSuTheme
>>>>>>> 71bf46a1dc25c38d9e89c14e39e02f486b25cb8a

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
<<<<<<< HEAD

        val appContainer = (application as TempSuApplication).container

        setContent {
            val viewModel: TempSuViewModel = viewModel(
                factory = TempSuViewModel.Factory(
                    backend = appContainer.backend,
                    preferencesRepository = appContainer.preferencesRepository
                )
            )
            val prefs by viewModel.preferences.collectAsStateWithLifecycle()

            TempSuTheme(themeMode = prefs.themeMode) {
                TempSuNavHost(viewModel = viewModel)
=======
        val container = (application as TempSuApplication).container

        setContent {
            val settingsViewModel: SettingsViewModel = viewModel(
                factory = SettingsViewModel.Factory(container.settingsRepository)
            )
            val sessionViewModel: SessionViewModel = viewModel(
                factory = SessionViewModel.Factory(
                    repository = container.rootSessionRepository,
                    deviceInfoProvider = container.deviceInfoProvider
                )
            )
            val compatibilityViewModel: CompatibilityViewModel = viewModel(
                factory = CompatibilityViewModel.Factory(
                    deviceInfoProvider = container.deviceInfoProvider,
                    evaluator = container.compatibilityEvaluator,
                    sessionRepository = container.rootSessionRepository,
                    diagnosticsRepository = container.diagnosticsRepository
                )
            )
            val diagnosticsViewModel: DiagnosticsViewModel = viewModel(
                factory = DiagnosticsViewModel.Factory(
                    diagnosticsRepository = container.diagnosticsRepository,
                    sessionRepository = container.rootSessionRepository,
                    deviceInfoProvider = container.deviceInfoProvider
                )
            )

            val preferences by settingsViewModel.preferences.collectAsStateWithLifecycle()

            LaunchedEffect(preferences.autoCheckOnLaunch) {
                if (preferences.autoCheckOnLaunch) {
                    sessionViewModel.refreshStatus()
                }
            }

            TempSuTheme(
                themeMode = preferences.themeMode,
                dynamicColor = preferences.dynamicColor
            ) {
                TempSuAppShell(
                    sessionViewModel = sessionViewModel,
                    compatibilityViewModel = compatibilityViewModel,
                    diagnosticsViewModel = diagnosticsViewModel,
                    settingsViewModel = settingsViewModel,
                    preferences = preferences
                )
>>>>>>> 71bf46a1dc25c38d9e89c14e39e02f486b25cb8a
            }
        }
    }
}

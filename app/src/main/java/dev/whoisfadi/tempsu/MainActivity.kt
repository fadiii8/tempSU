package dev.whoisfadi.tempsu

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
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

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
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
            }
        }
    }
}

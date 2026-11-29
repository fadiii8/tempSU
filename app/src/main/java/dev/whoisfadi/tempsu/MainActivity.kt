package dev.whoisfadi.tempsu

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import dev.whoisfadi.tempsu.ui.TempSuNavHost
import dev.whoisfadi.tempsu.ui.theme.TempSuTheme
import dev.whoisfadi.tempsu.ui.viewmodel.TempSuViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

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
            }
        }
    }
}

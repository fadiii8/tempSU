package dev.whoisfadi.tempsu

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import dev.whoisfadi.tempsu.ui.navigation.TempSuDestination
import dev.whoisfadi.tempsu.ui.screens.about.AboutScreen
import dev.whoisfadi.tempsu.ui.screens.compatibility.CompatibilityScreen
import dev.whoisfadi.tempsu.ui.screens.compatibility.CompatibilityViewModel
import dev.whoisfadi.tempsu.ui.screens.dashboard.DashboardScreen
import dev.whoisfadi.tempsu.ui.screens.dashboard.DashboardViewModel
import dev.whoisfadi.tempsu.ui.screens.deviceinfo.DeviceInfoScreen
import dev.whoisfadi.tempsu.ui.screens.deviceinfo.DeviceInfoViewModel
import dev.whoisfadi.tempsu.ui.screens.diagnostics.DiagnosticsScreen
import dev.whoisfadi.tempsu.ui.screens.diagnostics.DiagnosticsViewModel
import dev.whoisfadi.tempsu.ui.screens.settings.SettingsScreen
import dev.whoisfadi.tempsu.ui.screens.settings.SettingsViewModel
import dev.whoisfadi.tempsu.ui.theme.TempSuTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val appContainer = (application as TempSuApplication).container

        setContent {
            val settings by appContainer.settingsRepository.settings.collectAsStateWithLifecycle()

            TempSuTheme(
                themeMode = settings.themeMode,
                dynamicColor = settings.dynamicColorEnabled
            ) {
                TempSuApp(
                    appContainer = appContainer,
                    showDemoBanner = settings.showDemoBanner
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TempSuApp(
    appContainer: AppContainer,
    showDemoBanner: Boolean
) {
    val navController = rememberNavController()
    val snackbarHostState = remember { SnackbarHostState() }
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: TempSuDestination.DASHBOARD.route

    val currentDestination = TempSuDestination.entries.firstOrNull { it.route == currentRoute }
        ?: TempSuDestination.DASHBOARD

    val navigateTo: (TempSuDestination) -> Unit = { dest ->
        navController.navigate(dest.route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 600.dp

        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = currentDestination.label,
                            style = MaterialTheme.typography.titleLarge
                        )
                    },
                    actions = {
                        if (currentDestination != TempSuDestination.ABOUT) {
                            IconButton(onClick = { navigateTo(TempSuDestination.ABOUT) }) {
                                Icon(
                                    imageVector = Icons.Rounded.Info,
                                    contentDescription = "About tempSU"
                                )
                            }
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.background
                    )
                )
            },
            bottomBar = {
                if (!useRail) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                    ) {
                        TempSuDestination.bottomBarItems.forEach { dest ->
                            NavigationBarItem(
                                selected = currentDestination == dest,
                                onClick = { navigateTo(dest) },
                                icon = {
                                    Icon(
                                        imageVector = dest.icon,
                                        contentDescription = dest.label
                                    )
                                },
                                label = { Text(dest.label) }
                            )
                        }
                    }
                }
            },
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            containerColor = MaterialTheme.colorScheme.background
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                    ) {
                        TempSuDestination.entries.forEach { dest ->
                            NavigationRailItem(
                                selected = currentDestination == dest,
                                onClick = { navigateTo(dest) },
                                icon = {
                                    Icon(
                                        imageVector = dest.icon,
                                        contentDescription = dest.label
                                    )
                                },
                                label = { Text(dest.label) }
                            )
                        }
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = TempSuDestination.DASHBOARD.route,
                    modifier = Modifier.weight(1f),
                    enterTransition = { fadeIn() },
                    exitTransition = { fadeOut() }
                ) {
                    composable(TempSuDestination.DASHBOARD.route) {
                        val vm: DashboardViewModel = viewModel(
                            factory = DashboardViewModel.Factory(
                                appContainer.deviceRepository,
                                appContainer.rootSessionRepository
                            )
                        )
                        DashboardScreen(
                            viewModel = vm,
                            showDemoBanner = showDemoBanner,
                            snackbarHostState = snackbarHostState,
                            onNavigateCompatibility = { navigateTo(TempSuDestination.COMPATIBILITY) },
                            onNavigateDeviceInfo = { navigateTo(TempSuDestination.DEVICE_INFO) },
                            onNavigateDiagnostics = { navigateTo(TempSuDestination.DIAGNOSTICS) }
                        )
                    }

                    composable(TempSuDestination.COMPATIBILITY.route) {
                        val vm: CompatibilityViewModel = viewModel(
                            factory = CompatibilityViewModel.Factory(appContainer.rootSessionRepository)
                        )
                        CompatibilityScreen(
                            viewModel = vm,
                            showDemoBanner = showDemoBanner
                        )
                    }

                    composable(TempSuDestination.DEVICE_INFO.route) {
                        val vm: DeviceInfoViewModel = viewModel(
                            factory = DeviceInfoViewModel.Factory(appContainer.deviceRepository)
                        )
                        DeviceInfoScreen(viewModel = vm)
                    }

                    composable(TempSuDestination.DIAGNOSTICS.route) {
                        val vm: DiagnosticsViewModel = viewModel(
                            factory = DiagnosticsViewModel.Factory(appContainer.rootSessionRepository)
                        )
                        DiagnosticsScreen(
                            viewModel = vm,
                            showDemoBanner = showDemoBanner
                        )
                    }

                    composable(TempSuDestination.SETTINGS.route) {
                        val vm: SettingsViewModel = viewModel(
                            factory = SettingsViewModel.Factory(appContainer.settingsRepository)
                        )
                        SettingsScreen(
                            viewModel = vm,
                            onNavigateAbout = { navigateTo(TempSuDestination.ABOUT) }
                        )
                    }

                    composable(TempSuDestination.ABOUT.route) {
                        AboutScreen(
                            engineDescriptor = appContainer.rootSessionRepository.engineDescriptor
                        )
                    }
                }
            }
        }
    }
}

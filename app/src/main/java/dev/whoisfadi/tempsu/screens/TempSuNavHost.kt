package dev.whoisfadi.tempsu.screens

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.BugReport
import androidx.compose.material.icons.rounded.Dashboard
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Terminal
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import dev.whoisfadi.tempsu.compatibility.CompatibilityScreen
import dev.whoisfadi.tempsu.compatibility.CompatibilityViewModel
import dev.whoisfadi.tempsu.diagnostics.DiagnosticsScreen
import dev.whoisfadi.tempsu.diagnostics.DiagnosticsViewModel
import dev.whoisfadi.tempsu.session.SessionScreen
import dev.whoisfadi.tempsu.session.SessionViewModel
import dev.whoisfadi.tempsu.settings.SettingsScreen
import dev.whoisfadi.tempsu.settings.SettingsViewModel
import dev.whoisfadi.tempsu.settings.UserPreferences

enum class TempSuRoute(
    val route: String,
    val label: String,
    val icon: ImageVector?
) {
    DASHBOARD("dashboard", "Dashboard", Icons.Rounded.Dashboard),
    COMPATIBILITY("compatibility", "Compatibility", Icons.Rounded.Security),
    SESSION("session", "Session", Icons.Rounded.Terminal),
    DIAGNOSTICS("diagnostics", "Diagnostics", Icons.Rounded.BugReport),
    SETTINGS("settings", "Settings", Icons.Rounded.Settings),
    ABOUT("about", "About", null)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TempSuAppShell(
    sessionViewModel: SessionViewModel,
    compatibilityViewModel: CompatibilityViewModel,
    diagnosticsViewModel: DiagnosticsViewModel,
    settingsViewModel: SettingsViewModel,
    preferences: UserPreferences
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: TempSuRoute.DASHBOARD.route

    val sessionState by sessionViewModel.uiState.collectAsStateWithLifecycle()
    val compatibilitySummary by compatibilityViewModel.uiState.collectAsStateWithLifecycle()
    val diagnosticsState by diagnosticsViewModel.uiState.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(sessionState.bannerMessage) {
        val message = sessionState.bannerMessage
        if (message != null) {
            snackbarHostState.showSnackbar(message)
            sessionViewModel.dismissBanner()
        }
    }

    val topLevelRoutes = listOf(
        TempSuRoute.DASHBOARD,
        TempSuRoute.COMPATIBILITY,
        TempSuRoute.SESSION,
        TempSuRoute.DIAGNOSTICS,
        TempSuRoute.SETTINGS
    )

    val currentScreen = TempSuRoute.entries.find { it.route == currentRoute } ?: TempSuRoute.DASHBOARD

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (currentScreen == TempSuRoute.DASHBOARD) "tempSU" else currentScreen.label,
                        style = MaterialTheme.typography.titleLarge
                    )
                },
                navigationIcon = {
                    if (currentScreen == TempSuRoute.ABOUT) {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = "Back"
                            )
                        }
                    }
                },
                actions = {
                    if (currentScreen != TempSuRoute.ABOUT) {
                        IconButton(
                            onClick = { navController.navigate(TempSuRoute.ABOUT.route) }
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Info,
                                contentDescription = "About tempSU"
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        },
        bottomBar = {
            if (currentScreen != TempSuRoute.ABOUT) {
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surface
                ) {
                    topLevelRoutes.forEach { destination ->
                        NavigationBarItem(
                            selected = currentRoute == destination.route,
                            onClick = {
                                navController.navigate(destination.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = {
                                destination.icon?.let { icon ->
                                    Icon(imageVector = icon, contentDescription = destination.label)
                                }
                            },
                            label = {
                                Text(
                                    text = destination.label,
                                    maxLines = 1
                                )
                            }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = TempSuRoute.DASHBOARD.route,
            modifier = Modifier.padding(innerPadding),
            enterTransition = {
                if (preferences.animationsEnabled) fadeIn() else EnterTransition.None
            },
            exitTransition = {
                if (preferences.animationsEnabled) fadeOut() else ExitTransition.None
            }
        ) {
            composable(TempSuRoute.DASHBOARD.route) {
                DashboardScreen(
                    sessionState = sessionState,
                    compatibilitySummary = compatibilitySummary,
                    onCheckStatus = sessionViewModel::refreshStatus,
                    onStartSession = sessionViewModel::startSession,
                    onVerifyRoot = sessionViewModel::verifyRoot,
                    onEndSession = sessionViewModel::endSession,
                    onOpenDiagnostics = {
                        navController.navigate(TempSuRoute.DIAGNOSTICS.route) {
                            launchSingleTop = true
                        }
                    },
                    onOpenCompatibility = {
                        navController.navigate(TempSuRoute.COMPATIBILITY.route) {
                            launchSingleTop = true
                        }
                    }
                )
            }

            composable(TempSuRoute.COMPATIBILITY.route) {
                CompatibilityScreen(
                    summary = compatibilitySummary,
                    onRefreshCheck = {
                        compatibilityViewModel.logCompatibilityRefresh()
                        sessionViewModel.refreshStatus()
                    }
                )
            }

            composable(TempSuRoute.SESSION.route) {
                SessionScreen(
                    uiState = sessionState,
                    onCheckStatus = sessionViewModel::refreshStatus,
                    onStartSession = sessionViewModel::startSession,
                    onVerifyRoot = sessionViewModel::verifyRoot,
                    onEndSession = sessionViewModel::endSession,
                    onOpenDiagnostics = {
                        navController.navigate(TempSuRoute.DIAGNOSTICS.route) {
                            launchSingleTop = true
                        }
                    }
                )
            }

            composable(TempSuRoute.DIAGNOSTICS.route) {
                DiagnosticsScreen(
                    uiState = diagnosticsState,
                    onSelectCategory = diagnosticsViewModel::selectCategory,
                    onRunBackendCheck = diagnosticsViewModel::runBackendDiagnosticCheck,
                    onClearLogs = diagnosticsViewModel::clearLogs,
                    exportLogsText = diagnosticsViewModel::exportLogsText
                )
            }

            composable(TempSuRoute.SETTINGS.route) {
                SettingsScreen(
                    preferences = preferences,
                    onThemeModeChange = settingsViewModel::setThemeMode,
                    onDynamicColorChange = settingsViewModel::setDynamicColor,
                    onAnimationsChange = settingsViewModel::setAnimationsEnabled,
                    onAutoCheckChange = settingsViewModel::setAutoCheckOnLaunch,
                    onVerboseDiagnosticsChange = settingsViewModel::setVerboseDiagnostics,
                    onConfirmEndSessionChange = settingsViewModel::setConfirmBeforeEndSession,
                    onOpenAbout = {
                        navController.navigate(TempSuRoute.ABOUT.route)
                    }
                )
            }

            composable(TempSuRoute.ABOUT.route) {
                AboutScreen()
            }
        }
    }
}

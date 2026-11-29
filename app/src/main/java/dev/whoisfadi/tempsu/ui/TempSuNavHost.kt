package dev.whoisfadi.tempsu.ui

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import dev.whoisfadi.tempsu.ui.screens.AboutScreen
import dev.whoisfadi.tempsu.ui.screens.MainScreen
import dev.whoisfadi.tempsu.ui.screens.SettingsScreen
import dev.whoisfadi.tempsu.ui.viewmodel.TempSuViewModel

private object Routes {
    const val MAIN = "main"
    const val SETTINGS = "settings"
    const val ABOUT = "about"
}

@Composable
fun TempSuNavHost(viewModel: TempSuViewModel) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.MAIN,
        enterTransition = { fadeIn(animationSpec = tween(220)) },
        exitTransition = { fadeOut(animationSpec = tween(180)) }
    ) {
        composable(Routes.MAIN) {
            MainScreen(
                viewModel = viewModel,
                onNavigateToSettings = { navController.navigate(Routes.SETTINGS) },
                onNavigateToAbout = { navController.navigate(Routes.ABOUT) }
            )
        }
        composable(Routes.SETTINGS) {
            SettingsScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable(Routes.ABOUT) {
            AboutScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}

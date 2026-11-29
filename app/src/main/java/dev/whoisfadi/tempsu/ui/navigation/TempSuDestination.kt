package dev.whoisfadi.tempsu.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.Dashboard
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.PhoneAndroid
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.ui.graphics.vector.ImageVector

enum class TempSuDestination(
    val route: String,
    val label: String,
    val icon: ImageVector
) {
    DASHBOARD("dashboard", "Dashboard", Icons.Rounded.Dashboard),
    COMPATIBILITY("compatibility", "Compatibility", Icons.Rounded.VerifiedUser),
    DEVICE_INFO("device_info", "Device Info", Icons.Rounded.PhoneAndroid),
    DIAGNOSTICS("diagnostics", "Diagnostics", Icons.Rounded.Build),
    SETTINGS("settings", "Settings", Icons.Rounded.Settings),
    ABOUT("about", "About", Icons.Rounded.Info);

    companion object {
        val bottomBarItems = listOf(DASHBOARD, COMPATIBILITY, DEVICE_INFO, DIAGNOSTICS, SETTINGS)
    }
}

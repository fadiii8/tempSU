package dev.whoisfadi.tempsu.ui.screens.dashboard

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.Memory
import androidx.compose.material.icons.rounded.PhoneAndroid
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Terminal
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.whoisfadi.tempsu.data.model.RootSessionStatus
import dev.whoisfadi.tempsu.ui.components.ActionCard
import dev.whoisfadi.tempsu.ui.components.DemoBanner
import dev.whoisfadi.tempsu.ui.components.InfoCard
import dev.whoisfadi.tempsu.ui.components.InfoRowData
import dev.whoisfadi.tempsu.ui.components.SectionHeader
import dev.whoisfadi.tempsu.ui.components.StatusBadge
import dev.whoisfadi.tempsu.ui.components.TempSuLogo
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    viewModel: DashboardViewModel,
    showDemoBanner: Boolean,
    snackbarHostState: SnackbarHostState,
    onNavigateCompatibility: () -> Unit,
    onNavigateDeviceInfo: () -> Unit,
    onNavigateDiagnostics: () -> Unit
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(state.lastActionNotice) {
        val msg = state.lastActionNotice
        if (msg != null) {
            snackbarHostState.showSnackbar(msg)
            viewModel.clearNotice()
        }
    }

    val isDemoActive = state.sessionState.status == RootSessionStatus.DEMO_ACTIVE
    val formattedDuration = formatDuration(state.sessionState.sessionDurationSeconds)

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            AnimatedVisibility(
                visible = showDemoBanner,
                enter = fadeIn(),
                exit = fadeOut()
            ) {
                DemoBanner()
            }
        }

        // Hero Branding & Root Session Status Card
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(26.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerHigh
                )
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            TempSuLogo(size = 48.dp)
                            Column {
                                Text(
                                    text = "tempSU",
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "Temporary Root Manager • @whoisfadi",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        StatusBadge(
                            label = if (isDemoActive) "DEMO ACTIVE" else "DEMO MODE",
                            containerColor = if (isDemoActive) {
                                MaterialTheme.colorScheme.primaryContainer
                            } else {
                                MaterialTheme.colorScheme.tertiaryContainer
                            },
                            contentColor = if (isDemoActive) {
                                MaterialTheme.colorScheme.onPrimaryContainer
                            } else {
                                MaterialTheme.colorScheme.onTertiaryContainer
                            },
                            pulsing = isDemoActive
                        )
                    }

                    // Session Status + Timer Row
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLow
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(3.dp)
                            ) {
                                Text(
                                    text = "Root Session Status",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text = state.sessionState.status.label,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = if (isDemoActive) {
                                        MaterialTheme.colorScheme.primary
                                    } else {
                                        MaterialTheme.colorScheme.onSurface
                                    }
                                )
                                Text(
                                    text = state.sessionState.statusMessage,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            Column(
                                horizontalAlignment = Alignment.End,
                                verticalArrangement = Arrangement.spacedBy(2.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Timer,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.secondary,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Text(
                                        text = "Demo Timer",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Text(
                                    text = formattedDuration,
                                    style = MaterialTheme.typography.titleLarge.copy(
                                        fontFamily = FontFamily.Monospace,
                                        fontWeight = FontWeight.Bold
                                    ),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }

                    // Action Buttons
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = viewModel::toggleDemoSession,
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(14.dp),
                            colors = if (isDemoActive) {
                                ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.errorContainer,
                                    contentColor = MaterialTheme.colorScheme.onErrorContainer
                                )
                            } else {
                                ButtonDefaults.buttonColors()
                            }
                        ) {
                            Icon(
                                imageVector = if (isDemoActive) Icons.Rounded.Stop else Icons.Rounded.PlayArrow,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.size(6.dp))
                            Text(
                                text = if (isDemoActive) "Stop Demo" else "Start Demo Session",
                                style = MaterialTheme.typography.labelLarge
                            )
                        }

                        FilledTonalButton(
                            onClick = viewModel::openSessionSheet,
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Terminal,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.size(6.dp))
                            Text("Session Info")
                        }
                    }
                }
            }
        }

        // Device Telemetry Summary Card
        item {
            SectionHeader(title = "Device Telemetry")
            InfoCard(
                title = state.deviceInfo.displayModel,
                icon = Icons.Rounded.Memory,
                rows = listOf(
                    InfoRowData(
                        label = "Android Version",
                        value = "Android ${state.deviceInfo.androidVersion} (API ${state.deviceInfo.apiLevel})"
                    ),
                    InfoRowData(
                        label = "Kernel Version",
                        value = state.deviceInfo.kernelVersion,
                        monospace = true
                    ),
                    InfoRowData(
                        label = "CPU Architecture",
                        value = "${state.deviceInfo.primaryAbi} (${state.deviceInfo.cpuCores} cores)",
                        monospace = true
                    ),
                    InfoRowData(
                        label = "Compatibility",
                        value = state.compatibilityReport.status.label
                    )
                )
            )
        }

        // Main Action Cards
        item {
            SectionHeader(title = "Main Actions")
        }

        item {
            ActionCard(
                title = "Check Compatibility",
                subtitle = "Inspect ABI, API level, kernel telemetry & engine readiness",
                icon = Icons.Rounded.VerifiedUser,
                badgeText = state.compatibilityReport.status.label,
                accentColor = MaterialTheme.colorScheme.primary,
                onClick = onNavigateCompatibility
            )
        }

        item {
            ActionCard(
                title = "Root Session Status",
                subtitle = "Backend unavailable — view Demo Mode session details",
                icon = Icons.Rounded.Shield,
                badgeText = if (isDemoActive) "Simulated" else "Unavailable",
                accentColor = MaterialTheme.colorScheme.tertiary,
                onClick = viewModel::openSessionSheet
            )
        }

        item {
            ActionCard(
                title = "Device Information",
                subtitle = "Hardware, SoC, memory, security patch & build fingerprint",
                icon = Icons.Rounded.PhoneAndroid,
                accentColor = MaterialTheme.colorScheme.secondary,
                onClick = onNavigateDeviceInfo
            )
        }

        item {
            ActionCard(
                title = "Diagnostics",
                subtitle = "Run non-privileged interface checks and inspect live logs",
                icon = Icons.Rounded.Build,
                accentColor = MaterialTheme.colorScheme.primary,
                onClick = onNavigateDiagnostics
            )
        }

        item {
            ActionCard(
                title = "Session Information",
                subtitle = "Engine descriptor, duration ($formattedDuration), and backend state",
                icon = Icons.Rounded.Terminal,
                badgeText = "Demo",
                accentColor = MaterialTheme.colorScheme.secondary,
                onClick = viewModel::openSessionSheet
            )
        }

        item {
            Spacer(modifier = Modifier.height(8.dp))
        }
    }

    if (state.showSessionSheet) {
        ModalBottomSheet(
            onDismissRequest = viewModel::dismissSessionSheet,
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text(
                    text = "Session Information",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                DemoBanner(
                    title = "Root Backend Unavailable",
                    subtitle = "No authorized root backend is connected. Session state is simulated for UI demonstration."
                )
                InfoCard(
                    title = "Current Session",
                    rows = listOf(
                        InfoRowData("Status", state.sessionState.status.label),
                        InfoRowData("Mode", if (state.sessionState.isDemoMode) "Demonstration Mode" else "Production"),
                        InfoRowData("Backend Connected", if (state.sessionState.backendConnected) "Yes" else "No (Unavailable)"),
                        InfoRowData("Session Duration", "$formattedDuration (Demo)", monospace = true),
                        InfoRowData("Engine", "${state.sessionState.engineName} (${state.sessionState.engineVersion})", monospace = true),
                        InfoRowData("SU Manager", state.sessionState.selectedSuManager)
                    )
                )
            }
        }
    }
}

private fun formatDuration(totalSeconds: Long): String {
    val hours = totalSeconds / 3600
    val minutes = (totalSeconds % 3600) / 60
    val seconds = totalSeconds % 60
    return String.format(Locale.US, "%02d:%02d:%02d", hours, minutes, seconds)
}

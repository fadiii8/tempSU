package dev.whoisfadi.tempsu.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Android
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.DeveloperBoard
import androidx.compose.material.icons.rounded.Memory
import androidx.compose.material.icons.rounded.Smartphone
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.whoisfadi.tempsu.compatibility.CompatibilitySummary
import dev.whoisfadi.tempsu.core.util.TimeFormatter
import dev.whoisfadi.tempsu.session.SessionUiState
import dev.whoisfadi.tempsu.ui.components.CentralSessionCard
import dev.whoisfadi.tempsu.ui.components.MetricTile
import dev.whoisfadi.tempsu.ui.components.SectionHeader
import dev.whoisfadi.tempsu.ui.components.TempSuBrandHeader

@Composable
fun DashboardScreen(
    sessionState: SessionUiState,
    compatibilitySummary: CompatibilitySummary,
    onCheckStatus: () -> Unit,
    onStartSession: () -> Unit,
    onVerifyRoot: () -> Unit,
    onEndSession: () -> Unit,
    onOpenDiagnostics: () -> Unit,
    onOpenCompatibility: () -> Unit,
    modifier: Modifier = Modifier
) {
    val device = sessionState.deviceInfo

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            TempSuBrandHeader()
        }

        item {
            CentralSessionCard(
                sessionInfo = sessionState.sessionInfo,
                onCheckStatus = onCheckStatus,
                onStartSession = onStartSession,
                onVerifyRoot = onVerifyRoot,
                onEndSession = onEndSession,
                onOpenDiagnostics = onOpenDiagnostics
            )
        }

        item {
            SectionHeader(title = "Device & Environment")
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    MetricTile(
                        label = "Device Model",
                        value = "${device.manufacturer} ${device.model}",
                        supportingText = "Codename: ${device.device}",
                        icon = Icons.Rounded.Smartphone,
                        modifier = Modifier.weight(1f)
                    )
                    MetricTile(
                        label = "Android Version",
                        value = "Android ${device.androidVersion}",
                        supportingText = "API ${device.sdkInt} • ${device.securityPatch}",
                        icon = Icons.Rounded.Android,
                        modifier = Modifier.weight(1f)
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    MetricTile(
                        label = "Kernel Version",
                        value = device.kernelVersion,
                        supportingText = "Read-only os.version",
                        icon = Icons.Rounded.DeveloperBoard,
                        modifier = Modifier.weight(1f)
                    )
                    MetricTile(
                        label = "CPU Architecture",
                        value = device.primaryAbi,
                        supportingText = if (device.is64Bit) "64-bit ABI" else "32-bit ABI",
                        icon = Icons.Rounded.Memory,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        item {
            SectionHeader(
                title = "Compatibility Overview",
                action = {
                    TextButton(onClick = onOpenCompatibility) {
                        Text("Details")
                    }
                }
            )
        }

        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onOpenCompatibility),
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surfaceContainer,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = compatibilitySummary.overallSummary,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Last status check: ${TimeFormatter.formatDateTime(sessionState.sessionInfo.lastCheckedAtMillis)}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Icon(
                        imageVector = Icons.Rounded.ChevronRight,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

package dev.whoisfadi.tempsu.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.whoisfadi.tempsu.R
import dev.whoisfadi.tempsu.backend.BackendConnectionState
import dev.whoisfadi.tempsu.backend.RootVerificationState
import dev.whoisfadi.tempsu.ui.components.LiquidGlassBackground
import dev.whoisfadi.tempsu.ui.components.LiquidGlassCard
import dev.whoisfadi.tempsu.ui.components.StatusPill
import dev.whoisfadi.tempsu.ui.theme.LocalGlassPalette
import dev.whoisfadi.tempsu.ui.viewmodel.TempSuViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun MainScreen(
    viewModel: TempSuViewModel,
    onNavigateToSettings: () -> Unit,
    onNavigateToAbout: () -> Unit
) {
    val sessionState by viewModel.sessionState.collectAsStateWithLifecycle()
    val prefs by viewModel.preferences.collectAsStateWithLifecycle()
    val diagnostics by viewModel.diagnostics.collectAsStateWithLifecycle()
    val glass = LocalGlassPalette.current

    val connectionLabel = when (sessionState.connectionState) {
        BackendConnectionState.DISCONNECTED -> "Backend Disconnected"
        BackendConnectionState.CONNECTING -> "Connecting..."
        BackendConnectionState.CONNECTED -> "Backend Connected"
    }
    val connectionColor = when (sessionState.connectionState) {
        BackendConnectionState.DISCONNECTED -> glass.neutralAccent
        BackendConnectionState.CONNECTING -> glass.warningAccent
        BackendConnectionState.CONNECTED -> glass.successAccent
    }

    val rootLabel = when (sessionState.rootState) {
        RootVerificationState.NOT_VERIFIED -> "Root Not Verified"
        RootVerificationState.VERIFYING -> "Verifying..."
        RootVerificationState.VERIFIED_AUTHORIZED -> "Root Verified (Authorized)"
        RootVerificationState.VERIFICATION_FAILED -> "Verification Failed"
    }
    val rootColor = when (sessionState.rootState) {
        RootVerificationState.NOT_VERIFIED -> glass.neutralAccent
        RootVerificationState.VERIFYING -> glass.warningAccent
        RootVerificationState.VERIFIED_AUTHORIZED -> glass.successAccent
        RootVerificationState.VERIFICATION_FAILED -> glass.errorAccent
    }

    LiquidGlassBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Top Branding Bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_tempsu_logo),
                        contentDescription = "tempSU Logo",
                        modifier = Modifier.size(38.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "tempSU",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = "Temporary Root Manager",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    IconButton(onClick = onNavigateToSettings) {
                        Icon(
                            imageVector = Icons.Rounded.Settings,
                            contentDescription = "Settings",
                            tint = MaterialTheme.colorScheme.onBackground
                        )
                    }
                    IconButton(onClick = onNavigateToAbout) {
                        Icon(
                            imageVector = Icons.Rounded.Info,
                            contentDescription = "About",
                            tint = MaterialTheme.colorScheme.onBackground
                        )
                    }
                }
            }

            // Primary Status Card
            LiquidGlassCard(elevated = true) {
                Text(
                    text = "Session Overview",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(14.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Backend",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    StatusPill(label = connectionLabel, accentColor = connectionColor)
                }

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Root Access",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    StatusPill(label = rootLabel, accentColor = rootColor)
                }

                Spacer(modifier = Modifier.height(14.dp))
                HorizontalDivider(color = glass.borderBottom)
                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = sessionState.statusMessage,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )

                if (sessionState.backendName != null) {
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Provider: ${sessionState.backendName} ${sessionState.backendVersion.orEmpty()}".trim(),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Error Banner (when present)
            AnimatedVisibility(
                visible = sessionState.errorMessage != null,
                enter = fadeIn() + expandVertically(),
                exit = fadeOut() + shrinkVertically()
            ) {
                LiquidGlassCard(cornerRadius = 18.dp, contentPadding = 16.dp) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Warning,
                            contentDescription = "Status Warning",
                            tint = glass.warningAccent
                        )
                        Text(
                            text = sessionState.errorMessage.orEmpty(),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            // Main Action Area
            LiquidGlassCard {
                Text(
                    text = "Actions",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(14.dp))

                val isConnected = sessionState.connectionState == BackendConnectionState.CONNECTED
                val isRootActive = sessionState.rootState == RootVerificationState.VERIFIED_AUTHORIZED

                Button(
                    onClick = {
                        if (isConnected) viewModel.disconnectBackend() else viewModel.connectBackend()
                    },
                    enabled = !sessionState.isBusy,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    )
                ) {
                    if (sessionState.isBusy) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(18.dp),
                            strokeWidth = 2.dp,
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                    }
                    Text(
                        text = if (isConnected) "Disconnect Backend" else "Connect Authorized Backend",
                        fontWeight = FontWeight.SemiBold
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = {
                            if (isRootActive) {
                                viewModel.revokeTemporaryRoot()
                            } else {
                                viewModel.requestTemporaryRoot()
                            }
                        },
                        enabled = !sessionState.isBusy,
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text(
                            text = if (isRootActive) "Revoke Session" else "Request Temp Root",
                            maxLines = 1
                        )
                    }

                    OutlinedButton(
                        onClick = { viewModel.verifyRootStatus() },
                        enabled = !sessionState.isBusy,
                        modifier = Modifier.height(48.dp),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Refresh,
                            contentDescription = "Verify Status",
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(text = "Verify")
                    }
                }
            }

            // Optional Diagnostic Log (only when enabled in Settings)
            AnimatedVisibility(
                visible = prefs.diagnosticLoggingEnabled,
                enter = fadeIn() + expandVertically(),
                exit = fadeOut() + shrinkVertically()
            ) {
                LiquidGlassCard(cornerRadius = 20.dp, contentPadding = 16.dp) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Diagnostic Log",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        if (diagnostics.isNotEmpty()) {
                            OutlinedButton(
                                onClick = { viewModel.clearDiagnostics() },
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Text("Clear", style = MaterialTheme.typography.labelLarge)
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    if (diagnostics.isEmpty()) {
                        Text(
                            text = "No diagnostic events recorded yet.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    } else {
                        val formatter = SimpleDateFormat("HH:mm:ss", Locale.US)
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            diagnostics.takeLast(8).forEach { entry ->
                                val timeStr = formatter.format(Date(entry.timestampEpochMs))
                                Text(
                                    text = "[$timeStr] ${entry.level.name}: ${entry.message}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

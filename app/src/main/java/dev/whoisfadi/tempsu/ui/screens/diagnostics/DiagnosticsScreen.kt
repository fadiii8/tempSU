package dev.whoisfadi.tempsu.ui.screens.diagnostics

import android.content.Intent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.whoisfadi.tempsu.data.model.DiagnosticCheckResult
import dev.whoisfadi.tempsu.data.model.DiagnosticLogEntry
import dev.whoisfadi.tempsu.data.model.DiagnosticSeverity
import dev.whoisfadi.tempsu.ui.components.DemoBanner
import dev.whoisfadi.tempsu.ui.components.SectionHeader
import dev.whoisfadi.tempsu.ui.components.StatusBadge
import dev.whoisfadi.tempsu.ui.theme.MonospaceLabelStyle

@Composable
fun DiagnosticsScreen(
    viewModel: DiagnosticsViewModel,
    showDemoBanner: Boolean
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (showDemoBanner) {
            item {
                DemoBanner(
                    title = "Diagnostics (Demonstration Mode)",
                    subtitle = "Displays non-privileged telemetry and simulated backend status."
                )
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = viewModel::runDiagnostics,
                    enabled = !state.isRunning,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    if (state.isRunning) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(18.dp),
                            strokeWidth = 2.dp,
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Running...")
                    } else {
                        Icon(
                            imageVector = Icons.Rounded.PlayArrow,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Run Diagnostics")
                    }
                }

                FilledTonalButton(
                    onClick = {
                        val reportText = buildString {
                            appendLine("tempSU Diagnostic Report (Demo Mode)")
                            appendLine("====================================")
                            state.checks.forEach {
                                appendLine("- ${it.name}: ${it.value} [${it.statusLabel}]")
                            }
                            appendLine()
                            appendLine("Logs:")
                            state.logs.forEach {
                                appendLine("${it.timestamp} [${it.severity.tag}] ${it.component}: ${it.message}")
                            }
                        }
                        val intent = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(Intent.EXTRA_SUBJECT, "tempSU Diagnostic Report")
                            putExtra(Intent.EXTRA_TEXT, reportText)
                        }
                        context.startActivity(Intent.createChooser(intent, "Share Diagnostic Log"))
                    },
                    enabled = state.logs.isNotEmpty(),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Share,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Share")
                }
            }
        }

        if (state.checks.isNotEmpty()) {
            item {
                SectionHeader(title = "System & Engine Checks")
            }
            items(state.checks, key = { it.name }) { check ->
                DiagnosticCheckCard(check = check)
            }
        }

        if (state.logs.isNotEmpty()) {
            item {
                SectionHeader(title = "Diagnostic Log")
            }
            items(state.logs, key = { it.id }) { log ->
                DiagnosticLogRow(entry = log)
            }
        }
    }
}

@Composable
private fun DiagnosticCheckCard(check: DiagnosticCheckResult) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainer
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Text(
                    text = check.name,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = check.value,
                    style = MonospaceLabelStyle,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            StatusBadge(
                label = check.statusLabel,
                containerColor = if (check.healthy) {
                    MaterialTheme.colorScheme.primaryContainer
                } else {
                    MaterialTheme.colorScheme.tertiaryContainer
                },
                contentColor = if (check.healthy) {
                    MaterialTheme.colorScheme.onPrimaryContainer
                } else {
                    MaterialTheme.colorScheme.onTertiaryContainer
                }
            )
        }
    }
}

@Composable
private fun DiagnosticLogRow(entry: DiagnosticLogEntry) {
    val badgeColor = when (entry.severity) {
        DiagnosticSeverity.INFO -> MaterialTheme.colorScheme.secondaryContainer
        DiagnosticSeverity.DEMO -> MaterialTheme.colorScheme.primaryContainer
        DiagnosticSeverity.WARN -> MaterialTheme.colorScheme.tertiaryContainer
        DiagnosticSeverity.ERROR -> MaterialTheme.colorScheme.errorContainer
    }
    val badgeTextColor = when (entry.severity) {
        DiagnosticSeverity.INFO -> MaterialTheme.colorScheme.onSecondaryContainer
        DiagnosticSeverity.DEMO -> MaterialTheme.colorScheme.onPrimaryContainer
        DiagnosticSeverity.WARN -> MaterialTheme.colorScheme.onTertiaryContainer
        DiagnosticSeverity.ERROR -> MaterialTheme.colorScheme.onErrorContainer
    }

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = entry.timestamp,
                    style = MonospaceLabelStyle,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = badgeColor
                ) {
                    Text(
                        text = entry.severity.tag,
                        style = MaterialTheme.typography.labelSmall,
                        color = badgeTextColor,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
                Text(
                    text = entry.component,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            Text(
                text = entry.message,
                style = MonospaceLabelStyle,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

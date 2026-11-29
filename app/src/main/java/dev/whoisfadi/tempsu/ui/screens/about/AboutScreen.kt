package dev.whoisfadi.tempsu.ui.screens.about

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
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.Layers
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.whoisfadi.tempsu.BuildConfig
import dev.whoisfadi.tempsu.domain.engine.RootEngineDescriptor
import dev.whoisfadi.tempsu.ui.components.DemoBanner
import dev.whoisfadi.tempsu.ui.components.InfoCard
import dev.whoisfadi.tempsu.ui.components.InfoRowData
import dev.whoisfadi.tempsu.ui.components.TempSuLogo

@Composable
fun AboutScreen(
    engineDescriptor: RootEngineDescriptor
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerHigh
                )
            ) {
                Row(
                    modifier = Modifier.padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    TempSuLogo(size = 58.dp)
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = "tempSU",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "v${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE})",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "Developed by @whoisfadi",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        item {
            DemoBanner(
                title = "Clean Architecture & Demo Mode",
                subtitle = "tempSU isolates all privileged operations behind the RootEngine interface. No exploit payloads or privilege escalation code are included."
            )
        }

        item {
            InfoCard(
                title = "Application Identity",
                icon = Icons.Rounded.Code,
                rows = listOf(
                    InfoRowData("Package ID", BuildConfig.APPLICATION_ID, monospace = true),
                    InfoRowData("Developer", "@whoisfadi"),
                    InfoRowData("UI Toolkit", "Jetpack Compose • Material 3"),
                    InfoRowData("Architecture", "MVVM + Repository Pattern"),
                    InfoRowData("License", "MIT License")
                )
            )
        }

        item {
            InfoCard(
                title = "Active RootEngine Descriptor",
                icon = Icons.Rounded.Layers,
                rows = listOf(
                    InfoRowData("Engine ID", engineDescriptor.id, monospace = true),
                    InfoRowData("Display Name", engineDescriptor.displayName),
                    InfoRowData("Version", engineDescriptor.version, monospace = true),
                    InfoRowData("Demo Mode", if (engineDescriptor.isDemoMode) "Enabled" else "Disabled"),
                    InfoRowData(
                        "Backend Connected",
                        if (engineDescriptor.backendConnected) "Connected" else "Unavailable"
                    ),
                    InfoRowData(
                        "Capabilities",
                        engineDescriptor.capabilities.joinToString(", ")
                    )
                )
            )
        }
    }
}

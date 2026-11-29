package dev.whoisfadi.tempsu.ui.screens.deviceinfo

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Android
import androidx.compose.material.icons.rounded.Memory
import androidx.compose.material.icons.rounded.PhoneAndroid
import androidx.compose.material.icons.rounded.Security
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.whoisfadi.tempsu.ui.components.InfoCard
import dev.whoisfadi.tempsu.ui.components.InfoRowData

@Composable
fun DeviceInfoScreen(
    viewModel: DeviceInfoViewModel
) {
    val device by viewModel.deviceInfo.collectAsStateWithLifecycle()

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            InfoCard(
                title = "Hardware & Identity",
                icon = Icons.Rounded.PhoneAndroid,
                rows = listOf(
                    InfoRowData("Manufacturer", device.manufacturer),
                    InfoRowData("Model", device.model),
                    InfoRowData("Brand", device.brand),
                    InfoRowData("Device Codename", device.device, monospace = true),
                    InfoRowData("Hardware", device.hardware, monospace = true),
                    InfoRowData("Board", device.board, monospace = true),
                    InfoRowData("Bootloader", device.bootloader, monospace = true)
                )
            )
        }

        item {
            InfoCard(
                title = "Operating System & Kernel",
                icon = Icons.Rounded.Android,
                rows = listOf(
                    InfoRowData("Android Version", device.androidVersion),
                    InfoRowData("API Level", device.apiLevel.toString(), monospace = true),
                    InfoRowData("Security Patch", device.securityPatch, monospace = true),
                    InfoRowData("Build ID", device.buildId, monospace = true),
                    InfoRowData("Kernel Version", device.kernelVersion, monospace = true)
                )
            )
        }

        item {
            InfoCard(
                title = "CPU & Memory",
                icon = Icons.Rounded.Memory,
                rows = listOf(
                    InfoRowData("Primary ABI", device.primaryAbi, monospace = true),
                    InfoRowData(
                        "Supported ABIs",
                        device.supportedAbis.joinToString(", "),
                        monospace = true
                    ),
                    InfoRowData("CPU Cores", "${device.cpuCores} logical cores"),
                    InfoRowData("Total RAM", "${device.totalRamMb} MB", monospace = true),
                    InfoRowData("Available RAM", "${device.availableRamMb} MB", monospace = true)
                )
            )
        }

        item {
            InfoCard(
                title = "Build Fingerprint",
                icon = Icons.Rounded.Security,
                rows = listOf(
                    InfoRowData("Fingerprint", device.buildFingerprint, monospace = true)
                )
            )
        }
    }
}

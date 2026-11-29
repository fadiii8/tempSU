package dev.whoisfadi.tempsu.core.device

import android.os.Build
import dev.whoisfadi.tempsu.core.model.DeviceInfo
import java.io.File

interface DeviceInfoProvider {
    fun getDeviceInfo(): DeviceInfo
}

class AndroidDeviceInfoProvider : DeviceInfoProvider {

    override fun getDeviceInfo(): DeviceInfo {
        val abis = Build.SUPPORTED_ABIS?.toList().orEmpty()
        val primaryAbi = abis.firstOrNull() ?: "unknown"
        val is64Bit = Build.SUPPORTED_64_BIT_ABIS?.isNotEmpty() == true
        val osVersion = System.getProperty("os.version") ?: "unknown"
        val procVersion = readProcVersionSafely()

        return DeviceInfo(
            manufacturer = Build.MANUFACTURER.orEmpty().ifBlank { "Unknown" },
            brand = Build.BRAND.orEmpty().ifBlank { "Unknown" },
            model = Build.MODEL.orEmpty().ifBlank { "Unknown" },
            device = Build.DEVICE.orEmpty().ifBlank { "Unknown" },
            hardware = Build.HARDWARE.orEmpty().ifBlank { "Unknown" },
            board = Build.BOARD.orEmpty().ifBlank { "Unknown" },
            androidVersion = Build.VERSION.RELEASE.orEmpty().ifBlank { "Unknown" },
            sdkInt = Build.VERSION.SDK_INT,
            securityPatch = Build.VERSION.SECURITY_PATCH.orEmpty().ifBlank { "Unknown" },
            buildId = Build.DISPLAY.orEmpty().ifBlank { Build.ID.orEmpty() },
            kernelVersion = osVersion,
            kernelFullString = procVersion ?: osVersion,
            primaryAbi = primaryAbi,
            supportedAbis = abis,
            is64Bit = is64Bit
        )
    }

    private fun readProcVersionSafely(): String? {
        return runCatching {
            val file = File("/proc/version")
            if (file.exists() && file.canRead()) {
                file.readText().trim().takeIf { it.isNotBlank() }
            } else {
                null
            }
        }.getOrNull()
    }
}

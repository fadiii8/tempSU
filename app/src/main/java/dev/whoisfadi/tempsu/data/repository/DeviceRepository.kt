package dev.whoisfadi.tempsu.data.repository

import android.app.ActivityManager
import android.content.Context
import android.os.Build
import dev.whoisfadi.tempsu.data.model.DeviceInfo
import java.io.File

class DeviceRepository(private val context: Context) {

    fun getDeviceInfo(): DeviceInfo {
        val activityManager = context.getSystemService(Context.ACTIVITY_SERVICE) as? ActivityManager
        val memoryInfo = ActivityManager.MemoryInfo()
        activityManager?.getMemoryInfo(memoryInfo)

        val totalRamMb = memoryInfo.totalMem / (1024L * 1024L)
        val availableRamMb = memoryInfo.availMem / (1024L * 1024L)

        val kernelVersion = readKernelVersion()
        val abis = Build.SUPPORTED_ABIS?.toList().orEmpty()

        return DeviceInfo(
            manufacturer = Build.MANUFACTURER.orEmpty().replaceFirstChar { it.uppercase() },
            model = Build.MODEL.orEmpty(),
            brand = Build.BRAND.orEmpty(),
            device = Build.DEVICE.orEmpty(),
            hardware = Build.HARDWARE.orEmpty(),
            board = Build.BOARD.orEmpty(),
            androidVersion = Build.VERSION.RELEASE.orEmpty(),
            apiLevel = Build.VERSION.SDK_INT,
            securityPatch = Build.VERSION.SECURITY_PATCH.orEmpty(),
            kernelVersion = kernelVersion,
            primaryAbi = abis.firstOrNull() ?: "unknown",
            supportedAbis = abis,
            cpuCores = Runtime.getRuntime().availableProcessors(),
            totalRamMb = totalRamMb,
            availableRamMb = availableRamMb,
            buildFingerprint = Build.FINGERPRINT.orEmpty(),
            bootloader = Build.BOOTLOADER.orEmpty(),
            buildId = Build.DISPLAY.orEmpty()
        )
    }

    private fun readKernelVersion(): String {
        val osVersion = System.getProperty("os.version")
        return runCatching {
            val procFile = File("/proc/version")
            if (procFile.canRead()) {
                procFile.readText().trim().lineSequence().firstOrNull().orEmpty()
                    .take(96)
                    .ifBlank { osVersion ?: "Unknown" }
            } else {
                osVersion ?: "Unknown"
            }
        }.getOrElse { osVersion ?: "Unknown" }
    }
}

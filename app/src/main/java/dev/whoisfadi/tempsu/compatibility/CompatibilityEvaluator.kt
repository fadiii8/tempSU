package dev.whoisfadi.tempsu.compatibility

import dev.whoisfadi.tempsu.core.model.DeviceInfo
import dev.whoisfadi.tempsu.domain.model.BackendConnectionState

class CompatibilityEvaluator {

    fun evaluate(
        deviceInfo: DeviceInfo,
        backendState: BackendConnectionState
    ): CompatibilitySummary {
        val checks = mutableListOf<CompatibilityCheckItem>()

        // 1. Android SDK level
        val sdkSupported = deviceInfo.sdkInt >= 26
        checks += CompatibilityCheckItem(
            id = "android_sdk",
            title = "Android Platform Level",
            detail = "tempSU requires Android 8.0 (API 26) or newer.",
            observedValue = "Android ${deviceInfo.androidVersion} (API ${deviceInfo.sdkInt})",
            status = if (sdkSupported) CompatibilityStatus.SUPPORTED else CompatibilityStatus.UNSUPPORTED
        )

        // 2. CPU Architecture
        checks += CompatibilityCheckItem(
            id = "cpu_abi",
            title = "CPU Architecture",
            detail = "64-bit ABI support is recommended for modern temporary-root providers.",
            observedValue = deviceInfo.supportedAbis.joinToString(", ").ifBlank { deviceInfo.primaryAbi },
            status = if (deviceInfo.is64Bit) CompatibilityStatus.SUPPORTED else CompatibilityStatus.ADVISORY
        )

        // 3. Kernel Version
        checks += CompatibilityCheckItem(
            id = "kernel_version",
            title = "Linux Kernel Release",
            detail = "Observed read-only from system properties without privileged access.",
            observedValue = deviceInfo.kernelVersion,
            status = CompatibilityStatus.ADVISORY
        )

        // 4. Security Patch Level
        checks += CompatibilityCheckItem(
            id = "security_patch",
            title = "Android Security Patch",
            detail = "Provider compatibility depends on the attached RootBackend implementation.",
            observedValue = deviceInfo.securityPatch,
            status = CompatibilityStatus.ADVISORY
        )

        // 5. Authorized RootBackend
        checks += CompatibilityCheckItem(
            id = "backend_provider",
            title = "Authorized RootBackend",
            detail = "An external, authorized RootBackend must be bound to verify device-level support.",
            observedValue = backendState.label,
            status = if (backendState == BackendConnectionState.CONNECTED) {
                CompatibilityStatus.SUPPORTED
            } else {
                CompatibilityStatus.REQUIRES_BACKEND
            }
        )

        val overall = if (backendState == BackendConnectionState.CONNECTED) {
            "Platform checks passed; backend connected."
        } else {
            "Device environment inspected. Backend compatibility verification awaits an attached RootBackend."
        }

        return CompatibilitySummary(
            deviceLabel = "${deviceInfo.manufacturer} ${deviceInfo.model} (${deviceInfo.device})",
            androidReleaseLabel = "Android ${deviceInfo.androidVersion} • API ${deviceInfo.sdkInt}",
            kernelVersion = deviceInfo.kernelVersion,
            abiSummary = deviceInfo.primaryAbi,
            overallSummary = overall,
            checks = checks
        )
    }
}

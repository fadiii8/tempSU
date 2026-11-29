package dev.whoisfadi.tempsu

import dev.whoisfadi.tempsu.compatibility.CompatibilityEvaluator
import dev.whoisfadi.tempsu.compatibility.CompatibilityStatus
import dev.whoisfadi.tempsu.core.model.DeviceInfo
import dev.whoisfadi.tempsu.domain.model.BackendConnectionState
import org.junit.Assert.assertEquals
import org.junit.Test

class CompatibilityEvaluatorTest {

    @Test
    fun evaluate_marksBackendCheckAsRequiresBackendWhenDisconnected() {
        val evaluator = CompatibilityEvaluator()
        val device = DeviceInfo(
            manufacturer = "Google",
            brand = "google",
            model = "Pixel 8",
            device = "shiba",
            hardware = "shiba",
            board = "shiba",
            androidVersion = "15",
            sdkInt = 35,
            securityPatch = "2026-10-05",
            buildId = "AP3A.241005.015",
            kernelVersion = "6.1.99",
            kernelFullString = "Linux version 6.1.99",
            primaryAbi = "arm64-v8a",
            supportedAbis = listOf("arm64-v8a", "armeabi-v7a"),
            is64Bit = true
        )

        val summary = evaluator.evaluate(device, BackendConnectionState.DISCONNECTED)
        val backendCheck = summary.checks.first { it.id == "backend_provider" }
        assertEquals(CompatibilityStatus.REQUIRES_BACKEND, backendCheck.status)

        val sdkCheck = summary.checks.first { it.id == "android_sdk" }
        assertEquals(CompatibilityStatus.SUPPORTED, sdkCheck.status)
    }
}

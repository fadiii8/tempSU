package dev.whoisfadi.tempsu

import dev.whoisfadi.tempsu.data.model.CompatibilityStatus
import dev.whoisfadi.tempsu.data.model.DeviceInfo
import dev.whoisfadi.tempsu.data.model.RootSessionStatus
import dev.whoisfadi.tempsu.domain.engine.DemoRootEngine
import dev.whoisfadi.tempsu.domain.engine.RootActionResult
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class DemoRootEngineTest {

    private val sampleDevice = DeviceInfo(
        manufacturer = "Google",
        model = "Pixel 8",
        brand = "google",
        device = "shiba",
        hardware = "shiba",
        board = "shiba",
        androidVersion = "15",
        apiLevel = 35,
        securityPatch = "2025-01-05",
        kernelVersion = "6.1.75-android14",
        primaryAbi = "arm64-v8a",
        supportedAbis = listOf("arm64-v8a", "armeabi-v7a"),
        cpuCores = 8,
        totalRamMb = 8192L,
        availableRamMb = 4096L,
        buildFingerprint = "google/shiba/shiba:15/AP4A.250105.002/12701944:user/release-keys",
        bootloader = "ripcurrent-15.0",
        buildId = "AP4A.250105.002"
    )

    @Test
    fun `demo engine reports demo mode and no backend`() = runBlocking {
        val engine = DemoRootEngine()
        assertTrue(engine.descriptor.isDemoMode)
        assertFalse(engine.descriptor.backendConnected)

        val initialState = engine.observeSessionState().first()
        assertEquals(RootSessionStatus.INACTIVE, initialState.status)
        assertTrue(initialState.isDemoMode)
        assertFalse(initialState.backendConnected)
    }

    @Test
    fun `requestTemporarySession starts simulated demo session`() = runBlocking {
        val engine = DemoRootEngine()
        val result = engine.requestTemporarySession()
        assertTrue(result is RootActionResult.DemoSimulated)

        val activeState = engine.observeSessionState().first()
        assertEquals(RootSessionStatus.DEMO_ACTIVE, activeState.status)
        assertFalse(activeState.backendConnected)
    }

    @Test
    fun `checkCompatibility returns demo compatible report`() = runBlocking {
        val engine = DemoRootEngine()
        val report = engine.checkCompatibility(sampleDevice)
        assertEquals(CompatibilityStatus.DEMO_COMPATIBLE, report.status)
        assertTrue(report.items.isNotEmpty())
    }
}

package dev.whoisfadi.tempsu

import dev.whoisfadi.tempsu.core.model.AppError
import dev.whoisfadi.tempsu.core.model.AppResult
import dev.whoisfadi.tempsu.data.backend.DisconnectedRootBackend
import dev.whoisfadi.tempsu.domain.model.BackendConnectionState
import dev.whoisfadi.tempsu.domain.model.RootSessionState
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class DisconnectedRootBackendTest {

    @Test
    fun initialState_reportsBackendNotConnected() {
        val backend = DisconnectedRootBackend()
        assertEquals(BackendConnectionState.DISCONNECTED, backend.connectionState.value)
        assertEquals(RootSessionState.BACKEND_NOT_CONNECTED, backend.sessionInfo.value.sessionState)
        assertEquals("BACKEND NOT CONNECTED", backend.sessionInfo.value.sessionState.label)
    }

    @Test
    fun checkStatus_updatesTimestampWithoutSimulatingRoot() = runTest {
        val backend = DisconnectedRootBackend()
        val result = backend.checkStatus()
        assertTrue(result is AppResult.Success)
        val info = (result as AppResult.Success).data
        assertEquals(RootSessionState.BACKEND_NOT_CONNECTED, info.sessionState)
        assertNotNull(info.lastCheckedAtMillis)
        assertNull(info.lastVerifiedAtMillis)
    }

    @Test
    fun startVerifyAndEndSession_returnBackendNotConnectedError() = runTest {
        val backend = DisconnectedRootBackend()

        val start = backend.startSession()
        assertTrue(start is AppResult.Failure)
        assertTrue((start as AppResult.Failure).error is AppError.BackendNotConnected)

        val verify = backend.verifyRoot()
        assertTrue(verify is AppResult.Failure)
        assertTrue((verify as AppResult.Failure).error is AppError.BackendNotConnected)

        val end = backend.endSession()
        assertTrue(end is AppResult.Failure)
        assertTrue((end as AppResult.Failure).error is AppError.BackendNotConnected)
    }
}

package dev.whoisfadi.tempsu

import dev.whoisfadi.tempsu.backend.BackendConnectionState
import dev.whoisfadi.tempsu.backend.DefaultStubBackend
import dev.whoisfadi.tempsu.backend.RootVerificationState
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test

class DefaultStubBackendTest {

    @Test
    fun initialStateIsDisconnectedAndNotVerified() = runTest {
        val backend = DefaultStubBackend()
        val state = backend.state.value

        assertEquals(BackendConnectionState.DISCONNECTED, state.connectionState)
        assertEquals(RootVerificationState.NOT_VERIFIED, state.rootState)
    }

    @Test
    fun requestTemporaryRootWhileDisconnectedNeverClaimsVerifiedRoot() = runTest {
        val backend = DefaultStubBackend()
        backend.requestTemporaryRoot()

        val state = backend.state.value
        assertEquals(BackendConnectionState.DISCONNECTED, state.connectionState)
        assertEquals(RootVerificationState.NOT_VERIFIED, state.rootState)
        assertNotNull(state.errorMessage)
    }

    @Test
    fun connectWithoutAuthorizedServiceRemainsDisconnectedWithError() = runTest {
        val backend = DefaultStubBackend()
        backend.connect()

        val state = backend.state.value
        assertEquals(BackendConnectionState.DISCONNECTED, state.connectionState)
        assertEquals(RootVerificationState.NOT_VERIFIED, state.rootState)
        assertNotNull(state.errorMessage)
    }
}

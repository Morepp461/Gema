package com.morepp.gema

import com.morepp.gema.provider.LocalMockProvider
import com.morepp.gema.provider.ProviderResult
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ProviderContractTest {
    @Test
    fun mockProviderReturnsDiscoveryCatalog() = runBlocking {
        val result = LocalMockProvider().browse()
        assertTrue(result is ProviderResult.Success)
        assertEquals(5, (result as ProviderResult.Success).value.size)
    }

    @Test
    fun mockProviderSearchIsCaseInsensitive() = runBlocking {
        val result = LocalMockProvider().search("MIDNIGHT")
        assertTrue(result is ProviderResult.Success)
        assertEquals("Midnight Signals", (result as ProviderResult.Success).value.single().title)
    }
}

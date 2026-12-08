package com.morepp.gema

import com.morepp.gema.data.provider.MockMusicProvider
import com.morepp.gema.data.provider.ProviderResult
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MockMusicProviderTest {
    @Test fun discoveryReturnsSeedCatalog() = runBlocking {
        val result = MockMusicProvider().discover()
        assertTrue(result is ProviderResult.Success)
        assertEquals(4, (result as ProviderResult.Success).value.size)
    }

    @Test fun searchMatchesTitleAndArtistCaseInsensitively() = runBlocking {
        val result = MockMusicProvider().search("m83") as ProviderResult.Success
        assertEquals("Midnight City", result.value.single().title)
    }
}

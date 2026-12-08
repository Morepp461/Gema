package com.morepp.gema

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.morepp.gema.data.local.GemaDatabase
import com.morepp.gema.data.provider.MockMusicProvider
import com.morepp.gema.data.provider.ProviderResult
import com.morepp.gema.data.repository.MusicRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class MusicRepositoryTest {
    private lateinit var database: GemaDatabase
    private lateinit var repository: MusicRepository

    @Before
    fun setUp() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        database = Room.inMemoryDatabaseBuilder(context, GemaDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        repository = MusicRepository(MockMusicProvider(), database.trackDao())
    }

    @After
    fun tearDown() {
        database.close()
    }

    @Test
    fun mockDiscoveryPopulatesPersistentLibrary() = runBlocking {
        repository.initializeMockLibrary()

        val library = repository.library.first()
        assertEquals(4, library.size)
        assertEquals("Midnight City", library.first().title)
    }

    @Test
    fun initializationIsIdempotent() = runBlocking {
        repository.initializeMockLibrary()
        repository.initializeMockLibrary()

        assertEquals(4, repository.library.first().size)
    }

    @Test
    fun repositorySearchReturnsTypedProviderResult() = runBlocking {
        val result = repository.search("sunset")

        assertTrue(result is ProviderResult.Success)
        assertEquals("Sunset Lover", (result as ProviderResult.Success).value.single().title)
    }
}

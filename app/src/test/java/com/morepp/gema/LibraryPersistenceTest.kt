package com.morepp.gema

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.morepp.gema.data.local.GemaDatabase
import com.morepp.gema.data.local.TrackEntity
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class LibraryPersistenceTest {
    private lateinit var database: GemaDatabase

    @Before fun setUp() {
        database = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext<Context>(), GemaDatabase::class.java
        ).allowMainThreadQueries().build()
    }

    @After fun tearDown() = database.close()

    @Test fun insertedTrackIsAvailableFromLibraryFlow() = runBlocking {
        val track = TrackEntity("local-1", "provider-1", "Test Song", "Test Artist", null, 180000, null, 1L)
        database.trackDao().insertAll(listOf(track))
        assertEquals(listOf(track), database.trackDao().observeAll().first())
    }
}

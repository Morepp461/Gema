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
    private val context: Context by lazy { ApplicationProvider.getApplicationContext() }
    private val databaseName = "gema-persistence-test.db"
    private var database: GemaDatabase? = null

    @Before fun setUp() {
        context.deleteDatabase(databaseName)
        database = openDatabase()
    }

    @After fun tearDown() {
        database?.close()
        context.deleteDatabase(databaseName)
    }

    private fun openDatabase() = Room.databaseBuilder(
        context, GemaDatabase::class.java, databaseName
    ).allowMainThreadQueries().build()

    @Test fun librarySurvivesDatabaseCloseAndReopen() = runBlocking {
        val track = TrackEntity("local-1", "provider-1", "Test Song", "Test Artist", null, 180000, null, 1L)
        database!!.trackDao().insertAll(listOf(track))
        database!!.close()
        database = openDatabase()

        assertEquals(listOf(track), database!!.trackDao().observeAll().first())
    }
}

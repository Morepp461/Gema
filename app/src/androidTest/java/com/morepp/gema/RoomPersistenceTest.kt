package com.morepp.gema

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.morepp.gema.data.GemaDatabase
import com.morepp.gema.data.TrackEntity
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File

@RunWith(AndroidJUnit4::class)
class RoomPersistenceTest {
    @Test
    fun libraryDataSurvivesDatabaseReopen() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val file = File(context.cacheDir, "gema-room-persistence-test.db")
        file.delete()

        val first = Room.databaseBuilder(context, GemaDatabase::class.java, file.absolutePath).build()
        first.trackDao().upsertAll(
            listOf(TrackEntity("persist-1", "Persistent Track", "Test Artist", null, null, null, 120_000))
        )
        first.close()

        val reopened = Room.databaseBuilder(context, GemaDatabase::class.java, file.absolutePath).build()
        assertEquals(1, reopened.trackDao().count())
        reopened.close()
        file.delete()
    }
}

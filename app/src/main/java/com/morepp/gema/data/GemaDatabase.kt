package com.morepp.gema.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        TrackEntity::class,
        AlbumEntity::class,
        ArtistEntity::class,
        PlaylistEntity::class,
        PlaylistTrackOccurrenceEntity::class
    ],
    version = 1,
    exportSchema = true
)
abstract class GemaDatabase : RoomDatabase() {
    abstract fun trackDao(): TrackDao

    companion object {
        @Volatile private var INSTANCE: GemaDatabase? = null

        fun getInstance(context: Context): GemaDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    GemaDatabase::class.java,
                    "gema-library.db"
                ).build().also { INSTANCE = it }
            }
    }
}

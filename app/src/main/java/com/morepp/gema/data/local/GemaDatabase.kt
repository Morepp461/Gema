package com.morepp.gema.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [TrackEntity::class], version = 1, exportSchema = true)
abstract class GemaDatabase : RoomDatabase() {
    abstract fun trackDao(): TrackDao
}

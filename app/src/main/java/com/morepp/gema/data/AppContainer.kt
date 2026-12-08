package com.morepp.gema.data

import android.content.Context
import androidx.room.Room
import com.morepp.gema.data.local.GemaDatabase
import com.morepp.gema.data.preferences.SettingsRepository
import com.morepp.gema.data.provider.MockMusicProvider
import com.morepp.gema.data.repository.MusicRepository

class AppContainer(context: Context) {
    val database: GemaDatabase = Room.databaseBuilder(
        context.applicationContext,
        GemaDatabase::class.java,
        "gema.db"
    ).build()

    val settings = SettingsRepository(context.applicationContext)
    val provider = MockMusicProvider()
    val musicRepository = MusicRepository(provider, database.trackDao())
}

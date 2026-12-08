package com.morepp.gema

import android.app.Application
import com.morepp.gema.data.GemaDatabase
import com.morepp.gema.data.MusicRepository
import com.morepp.gema.provider.LocalMockProvider
import com.morepp.gema.settings.SettingsRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

class GemaApplication : Application() {
    private val applicationScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    lateinit var musicRepository: MusicRepository
        private set
    lateinit var settingsRepository: SettingsRepository
        private set

    override fun onCreate() {
        super.onCreate()
        musicRepository = MusicRepository(
            GemaDatabase.getInstance(this),
            LocalMockProvider()
        )
        settingsRepository = SettingsRepository(this)
        applicationScope.launch { musicRepository.initialize() }
    }
}

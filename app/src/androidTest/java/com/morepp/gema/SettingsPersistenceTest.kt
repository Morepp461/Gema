package com.morepp.gema

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.morepp.gema.settings.SettingsRepository
import com.morepp.gema.settings.ThemeMode
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class SettingsPersistenceTest {
    @Test
    fun themePreferenceSurvivesRepositoryRecreation() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<Context>()
        SettingsRepository(context).setTheme(ThemeMode.DARK)
        val restored = SettingsRepository(context).themeMode.first()
        assertEquals(ThemeMode.DARK, restored)
    }
}

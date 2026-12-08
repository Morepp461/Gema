package com.morepp.gema

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.morepp.gema.data.preferences.SettingsRepository
import com.morepp.gema.data.preferences.ThemePreference
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class SettingsRepositoryTest {
    @Test
    fun themePreferencePersistsAcrossRepositoryInstances() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<Context>()
        SettingsRepository(context).setTheme(ThemePreference.DARK)
        assertEquals(ThemePreference.DARK, SettingsRepository(context).theme.first())
    }
}

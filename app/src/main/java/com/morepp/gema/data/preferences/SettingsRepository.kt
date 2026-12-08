package com.morepp.gema.data.preferences

import android.content.Context
import androidx.annotation.StringRes
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.morepp.gema.R
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.settingsDataStore by preferencesDataStore(name = "gema_settings")

enum class ThemePreference(@StringRes val labelRes: Int) {
    SYSTEM(R.string.theme_system),
    LIGHT(R.string.theme_light),
    DARK(R.string.theme_dark)
}

class SettingsRepository(private val context: Context) {
    private val themeKey = stringPreferencesKey("theme")

    val theme: Flow<ThemePreference> = context.settingsDataStore.data.map { preferences ->
        runCatching { ThemePreference.valueOf(preferences[themeKey] ?: "SYSTEM") }
            .getOrDefault(ThemePreference.SYSTEM)
    }

    suspend fun setTheme(theme: ThemePreference) {
        context.settingsDataStore.edit { it[themeKey] = theme.name }
    }
}

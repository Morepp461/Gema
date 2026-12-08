package com.morepp.gema.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.isSystemInDarkTheme
import com.morepp.gema.data.preferences.ThemePreference

private val DarkColors = darkColorScheme(
    primary = GemaGold,
    secondary = GemaGold,
    background = GemaBackgroundDark,
    surface = GemaSurfaceDark
)

private val LightColors = lightColorScheme(
    primary = Color(0xFF80601F),
    secondary = Color(0xFF80601F)
)

@Composable
fun GemaTheme(preference: ThemePreference, content: @Composable () -> Unit) {
    val dark = when (preference) {
        ThemePreference.SYSTEM -> isSystemInDarkTheme()
        ThemePreference.LIGHT -> false
        ThemePreference.DARK -> true
    }
    MaterialTheme(colorScheme = if (dark) DarkColors else LightColors, content = content)
}

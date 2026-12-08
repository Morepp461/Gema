package com.morepp.gema

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.LibraryMusic
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.darkColorScheme
import com.morepp.gema.data.MusicRepository
import com.morepp.gema.data.TrackEntity
import com.morepp.gema.settings.SettingsRepository
import com.morepp.gema.settings.ThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.launch
import androidx.compose.runtime.rememberCoroutineScope

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val app = application as GemaApplication
            GemaApp(app.musicRepository, app.settingsRepository)
        }
    }
}

private data class Destination(val label: Int, val icon: ImageVector, val route: String)

private val destinations = listOf(
    Destination(R.string.nav_home, Icons.Rounded.Home, "Home"),
    Destination(R.string.nav_search, Icons.Rounded.Search, "Search"),
    Destination(R.string.nav_library, Icons.Rounded.LibraryMusic, "Library"),
    Destination(R.string.nav_downloads, Icons.Rounded.Download, "Downloads"),
    Destination(R.string.nav_history, Icons.Rounded.History, "History"),
    Destination(R.string.nav_settings, Icons.Rounded.Settings, "Settings")
)

@Composable
private fun GemaApp(repository: MusicRepository, settings: SettingsRepository) {
    val themeMode by settings.themeMode.collectAsStateWithLifecycle(initial = ThemeMode.SYSTEM)
    val dark = when (themeMode) {
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }
    MaterialTheme(
        colorScheme = if (dark) darkColorScheme(
            primary = Color(0xFFD6B56D),
            secondary = Color(0xFFD6B56D),
            background = Color(0xFF101014),
            surface = Color(0xFF19191F)
        ) else lightColorScheme(primary = Color(0xFF806126), secondary = Color(0xFF806126))
    ) {
        var selected by rememberSaveable { mutableStateOf("Home") }
        Scaffold(
            bottomBar = {
                NavigationBar {
                    destinations.forEach { destination ->
                        NavigationBarItem(
                            selected = selected == destination.route,
                            onClick = { selected = destination.route },
                            icon = { Icon(destination.icon, contentDescription = stringResource(destination.label)) },
                            label = { Text(stringResource(destination.label)) }
                        )
                    }
                }
            }
        ) { padding ->
            when (selected) {
                "Home" -> HomeScreen(repository, padding)
                "Search" -> SearchScreen(repository, padding)
                "Library" -> LibraryScreen(repository, padding)
                "Downloads" -> EmptyScreen(R.string.nav_downloads, R.string.downloads_empty, padding)
                "History" -> EmptyScreen(R.string.nav_history, R.string.history_empty, padding)
                else -> SettingsScreen(settings, themeMode, padding)
            }
        }
    }
}

@Composable
private fun HomeScreen(repository: MusicRepository, padding: PaddingValues) {
    val tracks by repository.library.collectAsState(initial = emptyList())
    ScreenColumn(R.string.home_title, padding) {
        Text(stringResource(R.string.home_subtitle), style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.height(12.dp))
        TrackList(tracks.take(5))
    }
}

@Composable
private fun SearchScreen(repository: MusicRepository, padding: PaddingValues) {
    var query by rememberSaveable { mutableStateOf("") }
    val resultsFlow: Flow<List<TrackEntity>> = if (query.isBlank()) flowOf(emptyList()) else repository.search(query)
    val results by resultsFlow.collectAsState(initial = emptyList())
    ScreenColumn(R.string.nav_search, padding) {
        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            label = { Text(stringResource(R.string.search_hint)) }
        )
        Spacer(Modifier.height(12.dp))
        TrackList(results)
    }
}

@Composable
private fun LibraryScreen(repository: MusicRepository, padding: PaddingValues) {
    val tracks by repository.library.collectAsState(initial = emptyList())
    ScreenColumn(R.string.library_title, padding) { TrackList(tracks) }
}

@Composable
private fun SettingsScreen(settings: SettingsRepository, themeMode: ThemeMode, padding: PaddingValues) {
    val scope = rememberCoroutineScope()
    ScreenColumn(R.string.nav_settings, padding) {
        Text(stringResource(R.string.settings_appearance), style = MaterialTheme.typography.titleMedium)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ThemeMode.entries.forEach { mode ->
                TextButton(onClick = { scope.launch { settings.setTheme(mode) } }) {
                    Text(if (themeMode == mode) "• ${mode.name.lowercase()}" else mode.name.lowercase())
                }
            }
        }
        Text(stringResource(R.string.settings_language), style = MaterialTheme.typography.titleMedium)
        Text(stringResource(R.string.settings_language_system))
    }
}

@Composable
private fun EmptyScreen(title: Int, message: Int, padding: PaddingValues) {
    ScreenColumn(title, padding) { Text(stringResource(message), color = MaterialTheme.colorScheme.onSurfaceVariant) }
}

@Composable
private fun ScreenColumn(title: Int, padding: PaddingValues, content: @Composable androidx.compose.foundation.layout.ColumnScope.() -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 20.dp, vertical = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(stringResource(title), style = MaterialTheme.typography.headlineMedium)
        content()
    }
}

@Composable
private fun TrackList(tracks: List<TrackEntity>) {
    LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        items(tracks, key = { it.id }) { track ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text(track.title, style = MaterialTheme.typography.titleMedium)
                    Text(track.artist, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    track.album?.let { Text(it, style = MaterialTheme.typography.labelSmall) }
                }
            }
        }
    }
}

package com.morepp.gema

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.lifecycleScope
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.*
import com.morepp.gema.data.AppContainer
import com.morepp.gema.data.preferences.ThemePreference
import com.morepp.gema.ui.navigation.Destination
import com.morepp.gema.ui.theme.GemaGold
import com.morepp.gema.ui.theme.GemaTheme
import com.morepp.gema.ui.viewmodel.*
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val container = (application as GemaApplication).container
        lifecycleScope.launch { container.musicRepository.initializeMockLibrary() }
        setContent { GemaRoot(container) }
    }
}

@Composable
private fun GemaRoot(container: AppContainer) {
    val scope = rememberCoroutineScope()
    val theme by container.settings.theme.collectAsStateWithLifecycle(initialValue = ThemePreference.SYSTEM)
    GemaTheme(theme) {
        val navController = rememberNavController()
        val destinations = Destination.entries
        Scaffold(
            bottomBar = {
                NavigationBar {
                    destinations.forEach { destination ->
                        val selected = currentRoute(navController) == destination.route
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                navController.navigate(destination.route) {
                                    popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = {
                                Icon(
                                    when (destination) {
                                        Destination.HOME -> Icons.Rounded.Home
                                        Destination.SEARCH -> Icons.Rounded.Search
                                        Destination.LIBRARY -> Icons.Rounded.LibraryMusic
                                        Destination.DOWNLOADS -> Icons.Rounded.Download
                                        Destination.HISTORY -> Icons.Rounded.History
                                        Destination.SETTINGS -> Icons.Rounded.Settings
                                    },
                                    contentDescription = destination.label
                                )
                            },
                            label = { Text(destination.label) }
                        )
                    }
                }
            }
        ) { padding ->
            NavHost(navController, startDestination = Destination.HOME.route, modifier = Modifier.padding(padding)) {
                composable(Destination.HOME.route) {
                    val vm: HomeViewModel = viewModel(factory = SimpleFactory { HomeViewModel(container.musicRepository) })
                    val state by vm.state.collectAsStateWithLifecycle()
                    LaunchedEffect(Unit) { vm.load() }
                    TrackScreen(state)
                }
                composable(Destination.SEARCH.route) {
                    val vm: SearchViewModel = viewModel(factory = SimpleFactory { SearchViewModel(container.musicRepository) })
                    var query by rememberSaveable { mutableStateOf("") }
                    val state by vm.state.collectAsStateWithLifecycle()
                    Column(Modifier.fillMaxSize().padding(20.dp)) {
                        Text("Explore", style = MaterialTheme.typography.headlineMedium)
                        OutlinedTextField(
                            value = query,
                            onValueChange = { query = it; vm.search(it) },
                            modifier = Modifier.fillMaxWidth(),
                            placeholder = { Text(stringResource(R.string.search_hint)) },
                            singleLine = true
                        )
                        TrackList(state)
                    }
                }
                composable(Destination.LIBRARY.route) {
                    val vm: LibraryViewModel = viewModel(factory = SimpleFactory { LibraryViewModel(container.musicRepository) })
                    val tracks by vm.tracks.collectAsStateWithLifecycle(initialValue = emptyList())
                    Column(Modifier.fillMaxSize().padding(20.dp)) {
                        Text("Library", style = MaterialTheme.typography.headlineMedium)
                        if (tracks.isEmpty()) Text(stringResource(R.string.library_empty))
                        else TrackItems(tracks)
                    }
                }
                composable(Destination.SETTINGS.route) {
                    var selected by remember(theme) { mutableStateOf(theme) }
                    Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        Text(stringResource(R.string.settings_title), style = MaterialTheme.typography.headlineMedium)
                        Text(stringResource(R.string.settings_theme), style = MaterialTheme.typography.titleMedium)
                        ThemePreference.entries.forEach { option ->
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                RadioButton(
                                    selected = selected == option,
                                    onClick = { selected = option; scope.launch { container.settings.setTheme(option) } }
                                )
                                Text(option.name.lowercase().replaceFirstChar { it.uppercase() })
                            }
                        }
                    }
                }
                composable(Destination.DOWNLOADS.route) {
                    EmptyDestination("Downloads", "Downloads will appear here when offline support is implemented.")
                }
                composable(Destination.HISTORY.route) {
                    EmptyDestination("History", "Listening history will appear here.")
                }
            }
        }
    }
}

@Composable
private fun TrackScreen(state: TrackListState) {
    LazyColumn(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item {
            Text("Gema", style = MaterialTheme.typography.displaySmall, color = GemaGold)
            Text(stringResource(R.string.home_greeting), color = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(Modifier.height(12.dp))
            Text(stringResource(R.string.home_discover), style = MaterialTheme.typography.titleLarge)
        }
        item { TrackList(state) }
    }
}

@Composable
private fun TrackList(state: TrackListState) {
    when {
        state.loading -> CircularProgressIndicator()
        state.error != null -> Text(state.error, color = MaterialTheme.colorScheme.error)
        state.items.isEmpty() -> Text("No matching music yet.")
        else -> TrackItems(state.items)
    }
}

@Composable
private fun TrackItems(tracks: List<com.morepp.gema.data.local.TrackEntity>) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        tracks.forEach { track ->
            ListItem(
                headlineContent = { Text(track.title) },
                supportingContent = { Text(track.artist + (track.album?.let { " • $it" } ?: "")) },
                leadingContent = { Icon(Icons.Rounded.MusicNote, contentDescription = null) }
            )
            HorizontalDivider()
        }
    }
}

@Composable
private fun EmptyDestination(title: String, description: String) {
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.Center) {
        Text(title, style = MaterialTheme.typography.headlineMedium)
        Text(description, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun currentRoute(navController: androidx.navigation.NavHostController): String? =
    navController.currentBackStackEntryAsState().value?.destination?.route

private class SimpleFactory<T : androidx.lifecycle.ViewModel>(private val create: () -> T) : androidx.lifecycle.ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <VM : androidx.lifecycle.ViewModel> create(modelClass: Class<VM>): VM = create() as VM
}

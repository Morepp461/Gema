package com.morepp.gema

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.LibraryMusic
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { GemaApp() }
    }
}

private val GemaGold = Color(0xFFD6B56D)
private val GemaBackground = Color(0xFF101014)

@Composable
private fun GemaApp() {
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }
    val labels = listOf("Home", "Search", "Library", "Settings")
    val icons = listOf(Icons.Rounded.Home, Icons.Rounded.Search, Icons.Rounded.LibraryMusic, Icons.Rounded.Settings)

    MaterialTheme(colorScheme = darkColorScheme(
        primary = GemaGold,
        secondary = GemaGold,
        background = GemaBackground,
        surface = Color(0xFF19191F)
    )) {
        Surface(modifier = Modifier.fillMaxSize(), color = GemaBackground) {
            Scaffold(
                containerColor = GemaBackground,
                bottomBar = {
                    NavigationBar(containerColor = Color(0xFF19191F)) {
                        labels.forEachIndexed { index, label ->
                            NavigationBarItem(
                                selected = selectedTab == index,
                                onClick = { selectedTab = index },
                                icon = { Icon(icons[index], contentDescription = label) },
                                label = { Text(label) }
                            )
                        }
                    }
                }
            ) { padding ->
                Column(
                    modifier = Modifier.fillMaxSize().padding(padding).padding(24.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Gema", style = MaterialTheme.typography.displayMedium, color = GemaGold)
                    Text(
                        when (selectedTab) {
                            0 -> "Your music, your space."
                            1 -> "Find the music you love."
                            2 -> "Your library will live here."
                            else -> "Make Gema yours."
                        },
                        modifier = Modifier.padding(top = 12.dp),
                        color = Color.LightGray
                    )
                }
            }
        }
    }
}

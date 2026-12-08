package com.morepp.gema.ui.navigation

import androidx.annotation.StringRes
import com.morepp.gema.R

enum class Destination(val route: String, @StringRes val labelRes: Int) {
    HOME("home", R.string.nav_home),
    SEARCH("search", R.string.nav_search),
    LIBRARY("library", R.string.nav_library),
    DOWNLOADS("downloads", R.string.nav_downloads),
    HISTORY("history", R.string.nav_history),
    SETTINGS("settings", R.string.nav_settings)
}

package com.morepp.gema

import android.app.Application
import com.morepp.gema.data.AppContainer

class GemaApplication : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}

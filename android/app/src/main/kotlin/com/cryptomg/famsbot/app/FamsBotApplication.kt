package com.cryptomg.famsbot.app

import android.app.Application
import com.cryptomg.famsbot.app.di.AppContainer

class FamsBotApplication : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}

package com.example.watchgames

import android.app.Application
import com.example.watchgames.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class WatchGamesApp : Application() {

    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@WatchGamesApp)
            modules(appModule)
        }
    }
}

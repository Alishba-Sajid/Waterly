package com.example.waterly

import android.app.Application
import com.example.waterly.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class WaterlyApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@WaterlyApplication)
            modules(appModule)
        }
    }
}

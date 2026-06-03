package com.opentech.othf.demoapp

import android.app.Application
import com.opentech.othf.api.OthfApp


class App : Application() {
    override fun onCreate() {
        super.onCreate()

        val configFile = "config.json"
        OthfApp.init(
            this,
            configFile
        )
    }
}

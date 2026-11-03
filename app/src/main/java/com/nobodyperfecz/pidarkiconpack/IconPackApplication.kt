package com.nobodyperfecz.pidarkiconpack

import android.app.Application

class IconPackApplication : Application() {

    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}

package com.hugodev.upred

import android.app.Application
import com.hugodev.upred.core.di.AppContainer

class UPRedApplication : Application() {
    lateinit var appContainer: AppContainer

    override fun onCreate() {
        super.onCreate()
        appContainer = AppContainer(this)
    }
}

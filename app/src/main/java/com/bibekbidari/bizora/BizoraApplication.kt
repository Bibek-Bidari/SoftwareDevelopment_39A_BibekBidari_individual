package com.bibekbidari.bizora

import android.app.Application
import com.bibekbidari.bizora.utils.AppContainer

/**
 * Application entry point initializing the manual dependency container.
 */
class BizoraApplication : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(applicationContext)
    }
}

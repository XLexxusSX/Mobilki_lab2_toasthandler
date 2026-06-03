package com.example.toasthandler

import android.app.Application
import timber.log.Timber

class ToastHandlerApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        Timber.plant(Timber.DebugTree())
    }
}
package com.aureapubishing.teaApp

import android.app.Application
import com.aureapubishing.teaApp.data.remote.ApiClient
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class TeaApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        ApiClient.init(this)
    }
}
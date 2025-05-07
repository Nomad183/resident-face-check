package com.example.parking.verify

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("resident-face-check", "engine ready=$ok ($message)") }
    }
}

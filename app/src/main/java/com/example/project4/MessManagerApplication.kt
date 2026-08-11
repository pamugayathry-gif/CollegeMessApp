package com.example.project4

import android.app.Application
import androidx.appcompat.app.AppCompatDelegate
import com.example.project4.utils.SharedPreferencesHelper

/**
 * MessManagerApplication handles global app initialization,
 * applying the user's saved Dark/Light/System theme mode on app startup.
 */
class MessManagerApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        val prefsHelper = SharedPreferencesHelper(this)
        val savedThemeMode = prefsHelper.getThemeMode()
        AppCompatDelegate.setDefaultNightMode(savedThemeMode)
    }
}

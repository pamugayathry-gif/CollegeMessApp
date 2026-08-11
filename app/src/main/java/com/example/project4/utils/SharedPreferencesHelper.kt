package com.example.project4.utils

import android.content.Context
import android.content.SharedPreferences

/**
 * SharedPreferencesHelper abstracts local key-value persistence for login session and settings.
 * Demonstrates Context parameter usage (context.getSharedPreferences).
 */
class SharedPreferencesHelper(context: Context) {

    private val prefs: SharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    companion object {
        private const val PREF_NAME = "CollegeMessPrefs"
        private const val KEY_IS_LOGGED_IN = "isLoggedIn"
        private const val KEY_USER_NAME = "userName"
        private const val KEY_USER_EMAIL = "userEmail"
        private const val KEY_REMEMBER_ME = "rememberMe"
        private const val KEY_NOTIFICATIONS_ENABLED = "notificationsEnabled"
        private const val KEY_THEME_MODE = "themeMode"
    }

    fun saveThemeMode(mode: Int) {
        prefs.edit().putInt(KEY_THEME_MODE, mode).apply()
    }

    fun getThemeMode(): Int {
        // Default to AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM (-1)
        return prefs.getInt(KEY_THEME_MODE, androidx.appcompat.app.AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM)
    }

    fun saveLoginSession(name: String, email: String, rememberMe: Boolean) {
        val editor = prefs.edit()
        editor.putBoolean(KEY_IS_LOGGED_IN, true)
        editor.putString(KEY_USER_NAME, name)
        editor.putString(KEY_USER_EMAIL, email)
        editor.putBoolean(KEY_REMEMBER_ME, rememberMe)
        editor.apply()
    }

    fun isLoggedIn(): Boolean {
        return prefs.getBoolean(KEY_IS_LOGGED_IN, false)
    }

    fun isRememberMeEnabled(): Boolean {
        return prefs.getBoolean(KEY_REMEMBER_ME, false)
    }

    fun getUserName(): String {
        return prefs.getString(KEY_USER_NAME, "Gayathry") ?: "Gayathry"
    }

    fun getUserEmail(): String {
        return prefs.getString(KEY_USER_EMAIL, "gayathry@college.edu") ?: "gayathry@college.edu"
    }

    fun setNotificationsEnabled(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_NOTIFICATIONS_ENABLED, enabled).apply()
    }

    fun isNotificationsEnabled(): Boolean {
        return prefs.getBoolean(KEY_NOTIFICATIONS_ENABLED, true)
    }

    fun isDaily8AmReminderSent(dateStr: String): Boolean {
        val key = "notif_8am_sent_${dateStr}"
        return prefs.getBoolean(key, false)
    }

    fun markDaily8AmReminderSent(dateStr: String) {
        val key = "notif_8am_sent_${dateStr}"
        prefs.edit().putBoolean(key, true).apply()
    }

    fun clearSession() {
        val editor = prefs.edit()
        editor.clear()
        editor.apply()
    }
}

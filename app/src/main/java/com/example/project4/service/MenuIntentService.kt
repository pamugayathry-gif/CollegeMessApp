package com.example.project4.service

import android.app.IntentService
import android.content.Intent
import android.util.Log

/**
 * Educational Demonstration: MenuIntentService
 * 
 * VIVA / CONCEPTUAL EXPLANATION:
 * 1. What was IntentService?
 *    IntentService was a base class for Service that handled asynchronous requests (expressed as Intents) on demand.
 *    It created a worker thread to handle each Intent sequentially, and automatically stopped itself when work was done.
 * 
 * 2. Why is IntentService Deprecated?
 *    Deprecated in API level 30 (Android 11).
 *    Background execution limits in modern Android (Oreo and later) prohibit starting background services arbitrarily.
 *    It also lacks modern lifecycle awareness, background task scheduling options, and retry policies.
 * 
 * 3. Modern Alternatives:
 *    - WorkManager: Recommended solution for persistent, deferrable background tasks (e.g. sync, cleanup).
 *    - Kotlin Coroutines / Flow: Recommended for asynchronous operations scoped to ViewModel/UI lifecycle.
 *    - JobScheduler: Recommended for system-scheduled network/charging constrained jobs.
 */
@Suppress("DEPRECATION")
class MenuIntentService : IntentService("MenuIntentService") {

    companion object {
        private const val TAG = "MenuIntentService"
        const val ACTION_PROCESS_MENU = "com.example.project4.ACTION_PROCESS_MENU"
    }

    override fun onHandleIntent(intent: Intent?) {
        if (intent?.action == ACTION_PROCESS_MENU) {
            Log.d(TAG, "MenuIntentService handling worker thread menu processing...")
            // Simulating background menu processing
            try {
                Thread.sleep(1000)
                Log.d(TAG, "Menu processing completed on worker thread")
            } catch (e: InterruptedException) {
                e.printStackTrace()
            }
        }
    }
}

package com.example.project4.service

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.util.Log
import android.widget.Toast
import com.example.project4.utils.NotificationHelper

/**
 * Service Demonstration: MessReminderService
 * Demonstrates a standard Android Service used for background tasks (e.g. meal status monitoring).
 * 
 * Educational Note:
 * Standard Services run on the application main looper thread by default.
 * For actual long-running tasks, modern Android uses WorkManager or JobScheduler.
 */
class MessReminderService : Service() {

    companion object {
        private const val TAG = "MessReminderService"
    }

    override fun onCreate() {
        super.onCreate()
        Log.d(TAG, "MessReminderService created")
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        Log.d(TAG, "MessReminderService started")

        // Send broadcast to MealReminderReceiver to evaluate favorites & schedule 8 AM reminder
        val checkIntent = Intent(applicationContext, com.example.project4.receiver.MealReminderReceiver::class.java).apply {
            action = com.example.project4.receiver.MealReminderReceiver.ACTION_8AM_DAILY_REMINDER
        }
        sendBroadcast(checkIntent)

        // Stop service self after dispatching check
        stopSelf()

        return START_NOT_STICKY
    }

    override fun onBind(intent: Intent?): IBinder? {
        return null // Unbound service
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "MessReminderService destroyed")
    }
}

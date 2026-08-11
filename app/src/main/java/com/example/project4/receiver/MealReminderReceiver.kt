package com.example.project4.receiver

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import com.example.project4.database.AppDatabase
import com.example.project4.model.SampleData
import com.example.project4.utils.NotificationHelper
import com.example.project4.utils.SharedPreferencesHelper
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

/**
 * BroadcastReceiver: MealReminderReceiver
 * Schedules and fires ONE daily reminder at 8:00 AM for the user's favorited meal/food items.
 *
 * Requirements:
 * 1. Fires only once at 8:00 AM each day.
 * 2. Combines all today's favorited meals into ONE single notification.
 * 3. Does not send duplicate notifications for the same day.
 * 4. Resets automatically the next day.
 * 5. Uses AlarmManager for reliable scheduling surviving app restart.
 */
class MealReminderReceiver : BroadcastReceiver() {

    companion object {
        private const val TAG = "MealReminderReceiver"
        const val ACTION_8AM_DAILY_REMINDER = "com.example.project4.ACTION_8AM_DAILY_REMINDER"
        const val ALARM_REQUEST_CODE = 8000

        /**
         * Schedules the daily 8:00 AM alarm using AlarmManager.
         */
        fun schedule8AmAlarm(context: Context) {
            val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as? AlarmManager ?: return

            val calendar = Calendar.getInstance().apply {
                set(Calendar.HOUR_OF_DAY, 8)
                set(Calendar.MINUTE, 0)
                set(Calendar.SECOND, 0)
                set(Calendar.MILLISECOND, 0)
            }

            // If 8:00 AM has already passed today, schedule for 8:00 AM tomorrow
            if (calendar.timeInMillis <= System.currentTimeMillis()) {
                calendar.add(Calendar.DAY_OF_YEAR, 1)
            }

            val intent = Intent(context, MealReminderReceiver::class.java).apply {
                action = ACTION_8AM_DAILY_REMINDER
            }

            val pendingIntent = PendingIntent.getBroadcast(
                context,
                ALARM_REQUEST_CODE,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )

            try {
                alarmManager.setAndAllowWhileIdle(
                    AlarmManager.RTC_WAKEUP,
                    calendar.timeInMillis,
                    pendingIntent
                )
                Log.d(TAG, "Scheduled next 8:00 AM daily reminder alarm for: ${calendar.time}")
            } catch (e: Exception) {
                Log.e(TAG, "Error scheduling 8:00 AM alarm", e)
            }
        }
    }

    override fun onReceive(context: Context, intent: Intent?) {
        Log.d(TAG, "MealReminderReceiver broadcast received: ${intent?.action}")

        val prefsHelper = SharedPreferencesHelper(context)
        if (!prefsHelper.isNotificationsEnabled()) {
            Log.d(TAG, "Notifications disabled in user settings. Skipping.")
            return
        }

        // Always ensure next 8:00 AM alarm is scheduled
        schedule8AmAlarm(context)

        val pendingResult = goAsync()

        CoroutineScope(Dispatchers.IO).launch {
            try {
                val calendar = Calendar.getInstance()
                val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH)
                val dateStr = dateFormat.format(calendar.time)

                // Check if today's 8:00 AM reminder was already sent
                if (prefsHelper.isDaily8AmReminderSent(dateStr)) {
                    Log.d(TAG, "8:00 AM reminder already sent today ($dateStr). Skipping duplicate.")
                    return@launch
                }

                val dayFormat = SimpleDateFormat("EEEE", Locale.ENGLISH)
                val currentDay = dayFormat.format(calendar.time) // e.g. "Monday"

                // Fetch today's menu
                val todayMenu = SampleData.getMenuForDay(currentDay)

                // Query Room Database for saved favourite foods
                val db = AppDatabase.getDatabase(context)
                val favouriteFoods = db.favouriteFoodDao().getAllFavouritesList()
                val favIds = favouriteFoods.map { it.foodId }.toSet()

                if (favIds.isEmpty()) {
                    Log.d(TAG, "User has no saved favourite foods. Skipping 8:00 AM reminder.")
                    return@launch
                }

                // Filter meals in today's menu that match user's favourites
                val todayFavMeals = todayMenu.meals.filter { meal ->
                    favIds.contains(meal.id)
                }

                if (todayFavMeals.isNotEmpty()) {
                    // Combine all today's favorited items into ONE single notification text
                    val combinedSummary = todayFavMeals.joinToString(", ") { meal ->
                        "${meal.foodName} (${meal.mealType.lowercase().replaceFirstChar { it.uppercase() }})"
                    }

                    Log.d(TAG, "Sending 8:00 AM daily favorites reminder: $combinedSummary")
                    val notificationHelper = NotificationHelper(context)
                    notificationHelper.sendDaily8AmFavoritesNotification(combinedSummary, todayFavMeals.size)

                    // Mark today's 8:00 AM reminder as sent in SharedPreferences
                    prefsHelper.markDaily8AmReminderSent(dateStr)
                } else {
                    Log.d(TAG, "No favourite foods on today's menu ($currentDay).")
                }

            } catch (e: Exception) {
                Log.e(TAG, "Error in 8:00 AM daily reminder evaluation", e)
            } finally {
                pendingResult.finish()
            }
        }
    }
}

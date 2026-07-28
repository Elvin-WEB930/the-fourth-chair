package com.example.util

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.example.MainActivity

object NotificationHelper {

    private const val CHANNEL_ID = "fourth_chair_daily_reflections"
    private const val CHANNEL_NAME = "Daily Personal Space Reflections"
    private const val CHANNEL_DESC = "Gentle daily and weekly reminders to take a moment for reflection in The Fourth Chair"
    private const val NOTIFICATION_ID = 4004

    val reflectionPrompts = listOf(
        "Which chair are you sitting in right now? 'Me', 'Myself', or 'I'?",
        "Take 2 minutes for your Personal Space today. The Room Without Walls awaits.",
        "Look into the Mirror That Never Lies: What truth are you carrying today?",
        "Drop a heavy thought into the River of Change and watch it float away.",
        "The Fourth Chair is empty and ready. Be still and listen within.",
        "A quiet moment unburdens the soul. Step into your Personal Space.",
        "What role is your mind playing today? Observe it from Chair 3 ('I').",
        "Reflect on your journey: Have you created room for your authentic self?",
        "Gentle reminder: Silence is not empty; it is full of answers.",
        "Visit the Burning Flame of Truth to realign with your deepest values."
    )

    fun createNotificationChannel(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val importance = NotificationManager.IMPORTANCE_DEFAULT
            val channel = NotificationChannel(CHANNEL_ID, CHANNEL_NAME, importance).apply {
                description = CHANNEL_DESC
            }
            val notificationManager: NotificationManager =
                context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }

    fun getRandomPrompt(): String {
        return reflectionPrompts.random()
    }

    fun showReflectionNotification(
        context: Context,
        title: String = "The Fourth Chair • Personal Space",
        message: String = getRandomPrompt()
    ) {
        createNotificationChannel(context)

        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        
        val pendingIntent: PendingIntent = PendingIntent.getActivity(
            context,
            0,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val builder = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle(title)
            .setContentText(message)
            .setStyle(NotificationCompat.BigTextStyle().bigText(message))
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)

        try {
            with(NotificationManagerCompat.from(context)) {
                notify(NOTIFICATION_ID, builder.build())
            }
        } catch (e: SecurityException) {
            // Permission might not be granted yet
        }
    }
}

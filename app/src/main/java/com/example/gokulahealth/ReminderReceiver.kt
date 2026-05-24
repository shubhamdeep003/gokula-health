package com.example.gokulahealth

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat

class ReminderReceiver : BroadcastReceiver() {

    override fun onReceive(
        context: Context,
        intent: Intent
    ) {

        val channelId = "vaccine_channel"

        val notificationManager =
            context.getSystemService(
                Context.NOTIFICATION_SERVICE
            ) as NotificationManager

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

            val channel = NotificationChannel(
                channelId,
                "Vaccination Reminder",
                NotificationManager.IMPORTANCE_HIGH
            )

            notificationManager
                .createNotificationChannel(channel)
        }

        val notification =
            NotificationCompat.Builder(context, channelId)
                .setContentTitle("Gokula Health")
                .setContentText("Vaccination Reminder!")
                .setSmallIcon(R.mipmap.ic_launcher)
                .build()

        notificationManager.notify(1, notification)
    }
}
package com.example.gokulahealth

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat

class NotificationReceiver : BroadcastReceiver() {

    override fun onReceive(
        context: Context,
        intent: Intent
    ) {

        val channelId = "vaccination_channel"

        val notificationManager =
            context.getSystemService(
                Context.NOTIFICATION_SERVICE
            ) as NotificationManager

        val channel =
            NotificationChannel(
                channelId,
                "Vaccination Reminder",
                NotificationManager.IMPORTANCE_HIGH
            )

        notificationManager.createNotificationChannel(
            channel
        )

        val notification =
            NotificationCompat.Builder(
                context,
                channelId
            )
                .setContentTitle(
                    "Vaccination Reminder"
                )
                .setContentText(
                    "Vaccination date reached"
                )
                .setSmallIcon(
                    android.R.drawable.ic_dialog_info
                )
                .build()

        notificationManager.notify(
            1,
            notification
        )
    }
}
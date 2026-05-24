package com.example.gokulahealth

import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.google.android.material.bottomnavigation.BottomNavigationView
import android.content.Intent

class MainActivity : AppCompatActivity() {

    private val channelId = "gokula_health_channel"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Bottom Navigation
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigation)

        bottomNav.setOnItemSelectedListener {

            when (it.itemId) {

                R.id.home -> {
                    Toast.makeText(this, "Home Clicked", Toast.LENGTH_SHORT).show()
                    true
                }

                R.id.appointment -> {

                    val intent = Intent(this, AppointmentActivity::class.java)
                    startActivity(intent)

                    true
                }

                R.id.profile -> {

                    val intent = Intent(this, ProfileActivity::class.java)
                    startActivity(intent)

                    true
                }

                else -> false
            }
        }

        // Create Notification Channel
        createNotificationChannel()

        // Notification Button
        val btnNotification = findViewById<Button>(R.id.btnNotification)

        btnNotification.setOnClickListener {

            // Build Notification
            val builder = NotificationCompat.Builder(this, channelId)
                .setSmallIcon(R.mipmap.ic_launcher)
                .setContentTitle("Vaccination Reminder")
                .setContentText("Your cattle vaccination is due tomorrow.")
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setAutoCancel(true)

            NotificationManagerCompat.from(this)
                .notify(1, builder.build())
        }
    }

    // Notification Channel Function
    private fun createNotificationChannel() {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

            val channel = NotificationChannel(
                channelId,
                "Gokula Health Notifications",
                NotificationManager.IMPORTANCE_HIGH
            )

            channel.description = "Notifications for cattle health reminders"

            val manager = getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }
    }
}
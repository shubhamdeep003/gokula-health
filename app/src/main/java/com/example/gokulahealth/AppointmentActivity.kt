package com.example.gokulahealth

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AppointmentActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_appointment)

        val btnBook = findViewById<Button>(R.id.btnBook)

        btnBook.setOnClickListener {

            Toast.makeText(
                this,
                "Appointment Booked Successfully",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
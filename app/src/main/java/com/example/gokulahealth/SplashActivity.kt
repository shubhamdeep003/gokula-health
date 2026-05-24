package com.example.gokulahealth

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val auth = FirebaseAuth.getInstance()

        if (auth.currentUser != null) {

            // User already logged in
            startActivity(
                Intent(this, MainActivity::class.java)
            )

        } else {

            // User not logged in
            startActivity(
                Intent(this, LoginActivity::class.java)
            )
        }

        finish()
    }
}
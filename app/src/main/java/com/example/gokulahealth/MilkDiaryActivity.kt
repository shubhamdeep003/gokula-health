package com.example.gokulahealth

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MilkDiaryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_milk_diary)

        val etCowName =
            findViewById<EditText>(R.id.etCowName)

        val etMorningMilk =
            findViewById<EditText>(R.id.etMorningMilk)

        val etEveningMilk =
            findViewById<EditText>(R.id.etEveningMilk)

        val btnCalculate =
            findViewById<Button>(R.id.btnCalculate)

        val tvTotalMilk =
            findViewById<TextView>(R.id.tvTotalMilk)

        btnCalculate.setOnClickListener {

            val cowName =
                etCowName.text.toString()

            val morningMilk =
                etMorningMilk.text.toString()

            val eveningMilk =
                etEveningMilk.text.toString()

            if (
                cowName.isEmpty() ||
                morningMilk.isEmpty() ||
                eveningMilk.isEmpty()
            ) {

                Toast.makeText(
                    this,
                    "Please fill all details",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                val totalMilk =
                    morningMilk.toDouble() +
                            eveningMilk.toDouble()

                tvTotalMilk.text =
                    "Total Milk for $cowName: $totalMilk L"

            }
            val btnVaccination =
                findViewById<Button>(R.id.btnVaccination)

            btnVaccination.setOnClickListener {

                val intent =
                    Intent(this, VaccinationActivity::class.java)

                startActivity(intent)

            }
        }
    }
}
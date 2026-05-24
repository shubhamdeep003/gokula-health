package com.example.gokulahealth

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class AddCattleActivity : AppCompatActivity() {

    private val cattleList = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_cattle)

        val etCowName =
            findViewById<EditText>(R.id.etCowName)

        val etEarTag =
            findViewById<EditText>(R.id.etEarTag)

        val btnSaveCow =
            findViewById<Button>(R.id.btnSaveCow)

        val recyclerView =
            findViewById<RecyclerView>(R.id.recyclerViewCattle)

        val adapter = CattleAdapter(cattleList)

        recyclerView.layoutManager =
            LinearLayoutManager(this)

        recyclerView.adapter = adapter

        btnSaveCow.setOnClickListener {

            val cowName =
                etCowName.text.toString()

            val earTag =
                etEarTag.text.toString()

            if (cowName.isEmpty() || earTag.isEmpty()) {

                Toast.makeText(
                    this,
                    "Please fill all details",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                val cattleData =
                    "Cow: $cowName | Ear Tag: $earTag"

                cattleList.add(cattleData)

                adapter.notifyDataSetChanged()

                Toast.makeText(
                    this,
                    "Cattle Saved Successfully",
                    Toast.LENGTH_SHORT
                ).show()

                etCowName.text.clear()
                etEarTag.text.clear()

            }
        }
    }
}
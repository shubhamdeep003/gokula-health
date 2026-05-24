package com.example.gokulahealth

import android.Manifest
import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import android.os.Bundle
import android.os.Environment
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream

class VaccinationActivity : AppCompatActivity() {

    private lateinit var recyclerVaccination: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_vaccination)

        // Notification Permission
        if (
            ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.POST_NOTIFICATIONS
            ) != PackageManager.PERMISSION_GRANTED
        ) {

            ActivityCompat.requestPermissions(
                this,
                arrayOf(
                    Manifest.permission.POST_NOTIFICATIONS
                ),
                1
            )
        }

        val etCowName =
            findViewById<EditText>(
                R.id.etCowName
            )

        val etVaccineName =
            findViewById<EditText>(
                R.id.etVaccineName
            )

        val etDate =
            findViewById<EditText>(
                R.id.etDate
            )

        val etSearch =
            findViewById<EditText>(
                R.id.etSearch
            )

        val btnSaveReminder =
            findViewById<Button>(
                R.id.btnSaveReminder
            )

        val btnLogout =
            findViewById<Button>(
                R.id.btnLogout
            )

        val btnExportPdf =
            findViewById<Button>(
                R.id.btnExportPdf
            )

        val tvTotalVaccines =
            findViewById<TextView>(
                R.id.tvTotalVaccines
            )

        val tvTotalCows =
            findViewById<TextView>(
                R.id.tvTotalCows
            )

        recyclerVaccination =
            findViewById(
                R.id.recyclerVaccination
            )

        recyclerVaccination.layoutManager =
            LinearLayoutManager(this)

        val db =
            AppDatabase.getDatabase(this)

        val dao =
            db.vaccinationDao()

        val auth =
            FirebaseAuth.getInstance()

        val firebaseDatabase =
            FirebaseDatabase.getInstance()

        val userId =
            auth.currentUser?.uid

        val vaccinationRef =
            firebaseDatabase.getReference(
                "users"
            ).child(
                userId ?: ""
            ).child(
                "vaccinations"
            )

        // SEARCH FEATURE
        etSearch.addTextChangedListener(
            object : TextWatcher {

                override fun beforeTextChanged(
                    s: CharSequence?,
                    start: Int,
                    count: Int,
                    after: Int
                ) {
                }

                override fun onTextChanged(
                    s: CharSequence?,
                    start: Int,
                    before: Int,
                    count: Int
                ) {

                    searchVaccinations(
                        s.toString(),
                        tvTotalVaccines,
                        tvTotalCows
                    )
                }

                override fun afterTextChanged(
                    s: Editable?
                ) {
                }
            }
        )

        // LOAD DATA
        loadVaccinations(
            tvTotalVaccines,
            tvTotalCows
        )

        // LOGOUT
        btnLogout.setOnClickListener {

            auth.signOut()

            Toast.makeText(
                this,
                "Logged Out Successfully",
                Toast.LENGTH_SHORT
            ).show()

            val intent = Intent(
                this,
                LoginActivity::class.java
            )

            intent.flags =
                Intent.FLAG_ACTIVITY_NEW_TASK or
                        Intent.FLAG_ACTIVITY_CLEAR_TASK

            startActivity(intent)

            finish()
        }

        // SAVE VACCINATION
        btnSaveReminder.setOnClickListener {

            val cowName = etCowName.text.toString().trim()
            val vaccineName = etVaccineName.text.toString().trim()
            val date = etDate.text.toString().trim()

            if (cowName.isEmpty() || vaccineName.isEmpty() || date.isEmpty()) {

                Toast.makeText(
                    this,
                    "Please fill all fields",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            val vaccination = VaccinationEntity(
                cowName = cowName,
                vaccineName = vaccineName,
                vaccinationDate = date
            )

            CoroutineScope(Dispatchers.IO).launch {

                // SAVE IN ROOM DATABASE
                dao.insertVaccination(vaccination)

                // GET UPDATED LIST
                val vaccinationList = dao.getAllVaccinations()

                withContext(Dispatchers.Main) {

                    // UPDATE RECYCLERVIEW
                    recyclerVaccination.adapter =
                        VaccinationAdapter(
                            vaccinationList.toMutableList(),
                            dao
                        )

                    // UPDATE COUNTS
                    tvTotalVaccines.text =
                        "Total Vaccinations: ${vaccinationList.size}"

                    val uniqueCows =
                        vaccinationList.map {
                            it.cowName
                        }.distinct()

                    tvTotalCows.text =
                        "Total Cows: ${uniqueCows.size}"

                    // CLEAR FIELDS
                    etCowName.text.clear()
                    etVaccineName.text.clear()
                    etDate.text.clear()

                    Toast.makeText(
                        this@VaccinationActivity,
                        "Vaccination Saved",
                        Toast.LENGTH_SHORT
                    ).show()
                }

                // SHOW NOTIFICATION
                val intent = Intent(
                    this@VaccinationActivity,
                    NotificationReceiver::class.java
                )

                val pendingIntent =
                    PendingIntent.getBroadcast(
                        this@VaccinationActivity,
                        0,
                        intent,
                        PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
                    )

                val alarmManager =
                    getSystemService(ALARM_SERVICE) as AlarmManager

                alarmManager.set(
                    AlarmManager.RTC_WAKEUP,
                    System.currentTimeMillis() + 3000,
                    pendingIntent
                )
            }
        }

        // EXPORT PDF
        btnExportPdf.setOnClickListener {

            CoroutineScope(
                Dispatchers.IO
            ).launch {

                val vaccinationList =
                    dao.getAllVaccinations()

                val pdfDocument =
                    PdfDocument()

                val paint =
                    Paint()

                val pageInfo =
                    PdfDocument.PageInfo.Builder(
                        1200,
                        2000,
                        1
                    ).create()

                val page =
                    pdfDocument.startPage(
                        pageInfo
                    )

                val canvas =
                    page.canvas

                paint.textSize = 40f

                canvas.drawText(
                    "Vaccination Report",
                    300f,
                    80f,
                    paint
                )

                var yPosition = 160f

                vaccinationList.forEach {

                    canvas.drawText(
                        "Cow: ${it.cowName}",
                        100f,
                        yPosition,
                        paint
                    )

                    yPosition += 50f

                    canvas.drawText(
                        "Vaccine: ${it.vaccineName}",
                        100f,
                        yPosition,
                        paint
                    )

                    yPosition += 50f

                    canvas.drawText(
                        "Date: ${it.vaccinationDate}",
                        100f,
                        yPosition,
                        paint
                    )

                    yPosition += 80f
                }

                pdfDocument.finishPage(
                    page
                )

                val downloadsFolder =
                    Environment.getExternalStoragePublicDirectory(
                        Environment.DIRECTORY_DOWNLOADS
                    )

                val file =
                    File(
                        downloadsFolder,
                        "VaccinationReport.pdf"
                    )

                pdfDocument.writeTo(
                    FileOutputStream(file)
                )

                pdfDocument.close()

                withContext(
                    Dispatchers.Main
                ) {

                    Toast.makeText(
                        this@VaccinationActivity,
                        "PDF Saved in Downloads",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }
    }

    // LOAD ALL DATA
    private fun loadVaccinations(
        tvTotalVaccines: TextView,
        tvTotalCows: TextView
    ) {

        val db =
            AppDatabase.getDatabase(this)

        val dao =
            db.vaccinationDao()

        CoroutineScope(
            Dispatchers.IO
        ).launch {

            val vaccinationList =
                dao.getAllVaccinations()

            withContext(
                Dispatchers.Main
            ) {

                val adapter =
                    VaccinationAdapter(
                        vaccinationList.toMutableList(),
                        dao
                    )

                recyclerVaccination.adapter =
                    adapter

                adapter.notifyDataSetChanged()

                tvTotalVaccines.text =
                    "Total Vaccinations: ${vaccinationList.size}"

                val uniqueCows =
                    vaccinationList.map {
                        it.cowName
                    }.distinct()

                tvTotalCows.text =
                    "Total Cows: ${uniqueCows.size}"
            }
        }
    }

    // SEARCH FUNCTION
    private fun searchVaccinations(
        query: String,
        tvTotalVaccines: TextView,
        tvTotalCows: TextView
    ) {

        val db =
            AppDatabase.getDatabase(this)

        val dao =
            db.vaccinationDao()

        CoroutineScope(
            Dispatchers.IO
        ).launch {

            val vaccinationList =
                dao.getAllVaccinations()

            val filteredList =
                if (query.trim().isEmpty()) {

                    vaccinationList

                } else {

                    vaccinationList.filter {

                        it.cowName.trim().contains(
                            query.trim(),
                            ignoreCase = true
                        ) ||

                                it.vaccineName.trim().contains(
                                    query.trim(),
                                    ignoreCase = true
                                )
                    }
                }

            withContext(
                Dispatchers.Main
            ) {

                val adapter =
                    VaccinationAdapter(
                        filteredList.toMutableList(),
                        dao
                    )

                recyclerVaccination.adapter =
                    adapter

                adapter.notifyDataSetChanged()

                tvTotalVaccines.text =
                    "Total Vaccinations: ${filteredList.size}"

                val uniqueCows =
                    filteredList.map {
                        it.cowName
                    }.distinct()

                tvTotalCows.text =
                    "Total Cows: ${uniqueCows.size}"

                // SEARCH RESULT MESSAGE
                if (
                    query.isNotEmpty()
                ) {

                    if (
                        filteredList.isEmpty()
                    ) {

                        Toast.makeText(
                            this@VaccinationActivity,
                            "No Result Found",
                            Toast.LENGTH_SHORT
                        ).show()

                    } else {

                        Toast.makeText(
                            this@VaccinationActivity,
                            "${filteredList.size} Result Found",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
            }
        }
    }
}
package com.example.gokulahealth

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "vaccination_table")
data class Vaccination(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val cowName: String,

    val vaccineName: String,

    val vaccinationDate: String
)
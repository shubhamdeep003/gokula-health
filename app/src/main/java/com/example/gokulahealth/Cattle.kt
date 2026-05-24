package com.example.gokulahealth

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cattle_table")
data class Cattle(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val cowName: String,

    val earTag: String
)
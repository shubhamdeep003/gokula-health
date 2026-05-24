package com.example.gokulahealth

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface CattleDao {

    @Insert
    suspend fun insertCattle(cattle: Cattle)

    @Query("SELECT * FROM cattle_table")
    suspend fun getAllCattle(): List<Cattle>
}
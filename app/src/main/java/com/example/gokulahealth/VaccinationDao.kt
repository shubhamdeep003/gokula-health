package com.example.gokulahealth

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Delete

@Dao
interface VaccinationDao {

    @Insert
    suspend fun insertVaccination(vaccination: VaccinationEntity)

    @Delete
    suspend fun deleteVaccination(
        vaccination: VaccinationEntity
    )

    @Query("SELECT * FROM vaccination_table")
    suspend fun getAllVaccinations(): List<VaccinationEntity>
}
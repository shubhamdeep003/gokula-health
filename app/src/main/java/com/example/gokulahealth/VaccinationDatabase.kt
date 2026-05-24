package com.example.gokulahealth

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [VaccinationEntity::class],
    version = 1
)

abstract class VaccinationDatabase : RoomDatabase() {

    abstract fun vaccinationDao(): VaccinationDao

    companion object {

        @Volatile
        private var INSTANCE: VaccinationDatabase? = null

        fun getDatabase(context: Context): VaccinationDatabase {

            return INSTANCE ?: synchronized(this) {

                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    VaccinationDatabase::class.java,
                    "vaccination_database"
                ).build()

                INSTANCE = instance

                instance
            }
        }
    }
}
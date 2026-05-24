package com.example.gokulahealth

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [VaccinationEntity::class],
    version = 1
)

abstract class AppDatabase : RoomDatabase() {

    abstract fun vaccinationDao():
            VaccinationDao

    companion object {

        private var INSTANCE:
                AppDatabase? = null

        fun getDatabase(
            context: Context
        ): AppDatabase {

            if (INSTANCE == null) {

                INSTANCE =
                    Room.databaseBuilder(
                        context.applicationContext,
                        AppDatabase::class.java,
                        "gokula_health_db"
                    ).build()
            }

            return INSTANCE!!
        }
    }
}
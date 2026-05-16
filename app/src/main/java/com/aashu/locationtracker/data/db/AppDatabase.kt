package com.aashu.locationtracker.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.aashu.locationtracker.data.model.LocationPoint
import com.aashu.locationtracker.data.model.TrackingSession

@Database(
    entities = [
        LocationPoint::class,
        TrackingSession::class
    ],
    version = 1,
    exportSchema = false
)

abstract class AppDatabase : RoomDatabase() {

    abstract fun locationDao(): LocationDao

    companion object {

        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {

            return INSTANCE ?: synchronized(this) {

                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "location_database"
                ).build()

                INSTANCE = instance

                instance
            }
        }
    }
}
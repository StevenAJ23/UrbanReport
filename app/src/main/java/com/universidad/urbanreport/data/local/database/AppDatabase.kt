package com.universidad.urbanreport.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.universidad.urbanreport.data.local.dao.IncidentDao
import com.universidad.urbanreport.data.local.entity.IncidentEntity

@Database(
    entities = [IncidentEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun incidentDao(): IncidentDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "urban_report.db"
                ).build().also { INSTANCE = it }
            }
    }
}

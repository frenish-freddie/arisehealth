package com.mrprince.arise.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

/**
 * Local Room database for ARISE offline-first persistence.
 */
@Database(
    entities = [PlayerProfileEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AriseDatabase : RoomDatabase() {

    abstract fun playerProfileDao(): PlayerProfileDao

    companion object {
        @Volatile
        private var instance: AriseDatabase? = null

        fun getInstance(context: Context): AriseDatabase {
            return instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    AriseDatabase::class.java,
                    "arise.db"
                ).build().also { instance = it }
            }
        }
    }
}

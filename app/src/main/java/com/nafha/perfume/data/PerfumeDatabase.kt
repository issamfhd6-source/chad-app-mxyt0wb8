package com.nafha.perfume.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [PerfumeEntity::class], version = 1, exportSchema = false)
abstract class PerfumeDatabase : RoomDatabase() {
    abstract fun perfumeDao(): PerfumeDao

    companion object {
        @Volatile
        private var INSTANCE: PerfumeDatabase? = null

        fun getDatabase(context: Context): PerfumeDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    PerfumeDatabase::class.java,
                    "perfume_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}

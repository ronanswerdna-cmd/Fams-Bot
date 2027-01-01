package com.cryptomg.famsbot.data.local.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [TaskEntity::class],
    version = 1,
    exportSchema = false
)
abstract class FamsBotDatabase : RoomDatabase() {
    abstract fun taskDao(): TaskDao

    companion object {
        private const val DB_NAME = "famsbot.db"

        fun create(context: Context): FamsBotDatabase {
            return Room.databaseBuilder(
                context.applicationContext,
                FamsBotDatabase::class.java,
                DB_NAME
            ).build()
        }
    }
}

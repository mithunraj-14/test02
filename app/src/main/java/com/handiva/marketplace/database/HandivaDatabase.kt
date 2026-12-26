package com.handiva.marketplace.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [FavoriteCraftEntity::class, RecentlyExploredEntity::class],
    version = 1,
    exportSchema = false,
)
abstract class HandivaDatabase : RoomDatabase() {
    abstract fun handivaDao(): HandivaDao

    companion object {
        @Volatile
        private var instance: HandivaDatabase? = null

        fun getInstance(context: Context): HandivaDatabase {
            return instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    HandivaDatabase::class.java,
                    "handiva_heritage.db"
                ).build().also { instance = it }
            }
        }
    }
}

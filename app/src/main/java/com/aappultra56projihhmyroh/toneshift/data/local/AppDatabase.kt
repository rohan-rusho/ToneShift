package com.aappultra56projihhmyroh.toneshift.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.aappultra56projihhmyroh.toneshift.data.local.dao.RewriteDao
import com.aappultra56projihhmyroh.toneshift.data.local.entity.RewriteEntity

@Database(entities = [RewriteEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun rewriteDao(): RewriteDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "toneshift_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}

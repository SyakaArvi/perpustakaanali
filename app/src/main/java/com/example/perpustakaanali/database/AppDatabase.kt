package com.example.perpustakaanali.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.perpustakaanali.model.Buku // IMPORT INI WAJIB ADA
import com.example.perpustakaanali.dao.BukuDao   // Import Dao juga

@Database(entities = [Buku::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun bukuDao(): BukuDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "database_perpustakaan"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
package com.example.perpustakaanali.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.perpustakaanali.model.Buku
import com.example.perpustakaanali.model.Anggota
import com.example.perpustakaanali.dao.BukuDao
import com.example.perpustakaanali.dao.AnggotaDao

// WAJIB: Tambahkan Anggota::class di dalam array entities
@Database(entities = [Buku::class, Anggota::class], version = 1, exportSchema = false)
abstract class BukuDatabase : RoomDatabase() {

    abstract fun bukuDao(): BukuDao
    abstract fun anggotaDao(): AnggotaDao

    companion object {
        @Volatile
        private var INSTANCE: BukuDatabase? = null

        fun getDatabase(context: Context): BukuDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    BukuDatabase::class.java,
                    "perpustakaan_db"
                )
                    // Jika Anda merubah struktur tabel, tambahkan fallbackToDestructiveMigration()
                    // Ini akan menghapus data lama dan membuat ulang tabel baru agar tidak error
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
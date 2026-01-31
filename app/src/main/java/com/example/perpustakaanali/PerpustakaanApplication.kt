package com.example.perpustakaanali

import android.app.Application
import com.example.perpustakaanali.database.BukuDatabase
import com.example.perpustakaanali.repository.PerpustakaanRepository

class PerpustakaanApplication : Application() {
    val database by lazy { BukuDatabase.getDatabase(this) }

    // Pastikan ini adalah PerpustakaanRepository
    val repository by lazy {
        PerpustakaanRepository(database.bukuDao(), database.anggotaDao())
    }
}
package com.example.perpustakaanali.repository

import com.example.perpustakaanali.dao.BukuDao
import com.example.perpustakaanali.model.Buku
import kotlinx.coroutines.flow.Flow

class BukuRepository(private val bukuDao: BukuDao) {

    // Mengambil semua data buku dari Dao
    val allBuku: Flow<List<Buku>> = bukuDao.getAllBuku()

    // Menjalankan fungsi insert di background thread (suspend)
    suspend fun insert(buku: Buku) {
        bukuDao.insertBuku(buku)
    }
}
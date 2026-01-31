package com.example.perpustakaanali.repository

import com.example.perpustakaanali.dao.BukuDao
import com.example.perpustakaanali.dao.AnggotaDao // Hanya satu import ini
import com.example.perpustakaanali.model.Buku
import com.example.perpustakaanali.model.Anggota
import kotlinx.coroutines.flow.Flow

class PerpustakaanRepository(
    private val bukuDao: BukuDao,
    private val anggotaDao: AnggotaDao
) {
    val allBuku: Flow<List<Buku>> = bukuDao.getAllBuku()
    val allAnggota: Flow<List<Anggota>> = anggotaDao.getAllAnggota()

    suspend fun insertBuku(buku: Buku) = bukuDao.insertBuku(buku)
    suspend fun insertAnggota(anggota: Anggota) = anggotaDao.insertAnggota(anggota)
}
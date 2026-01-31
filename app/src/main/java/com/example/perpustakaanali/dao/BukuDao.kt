package com.example.perpustakaanali.dao

import androidx.room.*
import com.example.perpustakaanali.model.Buku // IMPORT WAJIB
import kotlinx.coroutines.flow.Flow

@Dao
interface BukuDao {
    @Query("SELECT * FROM tabel_buku ORDER BY judul ASC")
    fun getAllBuku(): Flow<List<Buku>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertBuku(buku: Buku)
}
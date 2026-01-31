package com.example.perpustakaanali.dao

import androidx.room.*
import com.example.perpustakaanali.model.Anggota
import kotlinx.coroutines.flow.Flow

@Dao
interface AnggotaDao {
    @Query("SELECT * FROM tabel_anggota ORDER BY nama ASC")
    fun getAllAnggota(): Flow<List<Anggota>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAnggota(anggota: Anggota)
}
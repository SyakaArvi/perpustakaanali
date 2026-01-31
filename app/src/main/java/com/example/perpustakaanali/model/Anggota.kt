package com.example.perpustakaanali.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tabel_anggota")
data class Anggota(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0, // Nilai default 0 supaya bisa auto-increment
    val nama: String,
    val nim: String
)
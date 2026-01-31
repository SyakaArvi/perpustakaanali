package com.example.perpustakaanali.model // Pastikan package ini sesuai folder

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tabel_buku")
data class Buku(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val judul: String,
    val penulis: String
)
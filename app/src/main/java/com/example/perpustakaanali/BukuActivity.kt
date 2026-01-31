package com.example.perpustakaanali

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.perpustakaanali.viewmodel.BukuViewModel
import com.example.perpustakaanali.viewmodel.BukuViewModelFactory

class BukuActivity : AppCompatActivity() {

    // Ini adalah baris 15 yang bermasalah sebelumnya
    private val bukuViewModel: BukuViewModel by viewModels {
        BukuViewModelFactory((application as PerpustakaanApplication).repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_buku)

        // Logika simpan kamu di sini...
    }
}
package com.example.perpustakaanali

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.perpustakaanali.adapter.BukuAdapter
import com.example.perpustakaanali.viewmodel.BukuViewModel
import com.example.perpustakaanali.viewmodel.BukuViewModelFactory
import com.google.android.material.floatingactionbutton.FloatingActionButton

class ListBukuActivity : AppCompatActivity() {
    private val bukuViewModel: BukuViewModel by viewModels {
        BukuViewModelFactory((application as PerpustakaanApplication).repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list_buku)

        val recyclerView = findViewById<RecyclerView>(R.id.rvBuku)
        val adapter = BukuAdapter()
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(this)

        bukuViewModel.semuaBuku.observe(this) { buku ->
            buku?.let { adapter.submitList(it) }
        }

        findViewById<FloatingActionButton>(R.id.fabTambahBuku).setOnClickListener {
            startActivity(Intent(this, BukuActivity::class.java))
        }
    }
}
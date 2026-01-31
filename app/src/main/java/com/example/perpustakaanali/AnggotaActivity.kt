package com.example.perpustakaanali

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.perpustakaanali.model.Anggota
import com.example.perpustakaanali.viewmodel.PerpustakaanViewModel
import com.example.perpustakaanali.viewmodel.PerpustakaanViewModelFactory

class AnggotaActivity : AppCompatActivity() {

    // Inisialisasi ViewModel menggunakan Factory agar bisa mengakses Repository
    private val perpustakaanViewModel: PerpustakaanViewModel by viewModels {
        PerpustakaanViewModelFactory((application as PerpustakaanApplication).repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_anggota)

        // Inisialisasi View
        val etNama = findViewById<EditText>(R.id.etNamaAnggota)
        val etNim = findViewById<EditText>(R.id.etNimAnggota)
        val btnSimpan = findViewById<Button>(R.id.btnSimpanAnggota)

        btnSimpan.setOnClickListener {
            val nama = etNama.text.toString().trim()
            val nim = etNim.text.toString().trim()

            if (nama.isNotEmpty() && nim.isNotEmpty()) {
                // Membuat objek Anggota baru.
                // Kita hanya mengirim nama dan nim, ID akan otomatis (0) karena auto-increment di Room.
                val anggotaBaru = Anggota(nama = nama, nim = nim)

                // Simpan ke database melalui ViewModel
                perpustakaanViewModel.insertAnggota(anggotaBaru)

                Toast.makeText(this, "Anggota $nama berhasil disimpan", Toast.LENGTH_SHORT).show()

                // Menutup activity dan kembali ke layar sebelumnya
                finish()
            } else {
                Toast.makeText(this, "Harap isi Nama dan NIM!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
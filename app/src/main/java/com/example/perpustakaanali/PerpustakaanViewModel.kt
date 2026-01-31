package com.example.perpustakaanali.viewmodel

import androidx.lifecycle.*
import com.example.perpustakaanali.model.Anggota
import com.example.perpustakaanali.model.Buku
import com.example.perpustakaanali.repository.PerpustakaanRepository
import kotlinx.coroutines.launch

class PerpustakaanViewModel(private val repository: PerpustakaanRepository) : ViewModel() {

    // Data untuk diobservasi oleh UI
    val semuaBuku: LiveData<List<Buku>> = repository.allBuku.asLiveData()
    val semuaAnggota: LiveData<List<Anggota>> = repository.allAnggota.asLiveData()

    // Fungsi Tambah Buku
    fun insertBuku(buku: Buku) = viewModelScope.launch {
        repository.insertBuku(buku)
    }

    // Fungsi Tambah Anggota
    fun insertAnggota(anggota: Anggota) = viewModelScope.launch {
        repository.insertAnggota(anggota)
    }
}

// Factory ini digunakan untuk membuat instance ViewModel dengan parameter Repository
class PerpustakaanViewModelFactory(private val repository: PerpustakaanRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(PerpustakaanViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return PerpustakaanViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
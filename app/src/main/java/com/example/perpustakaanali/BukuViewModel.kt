package com.example.perpustakaanali.viewmodel

import androidx.lifecycle.*
import com.example.perpustakaanali.model.Buku
import com.example.perpustakaanali.repository.PerpustakaanRepository
import kotlinx.coroutines.launch

// UBAH: Gunakan PerpustakaanRepository di sini
class BukuViewModel(private val repository: PerpustakaanRepository) : ViewModel() {

    val semuaBuku: LiveData<List<Buku>> = repository.allBuku.asLiveData()

    fun insert(buku: Buku) = viewModelScope.launch {
        repository.insertBuku(buku)
    }
}

class BukuViewModelFactory(private val repository: PerpustakaanRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(BukuViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return BukuViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
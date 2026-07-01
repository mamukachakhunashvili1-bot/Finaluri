package com.example.myapplication.viewmodel

import androidx.lifecycle.*
import com.example.myapplication.data.SetupItem
import com.example.myapplication.data.SetupRepository
import kotlinx.coroutines.launch

class SetupViewModel(private val repository: SetupRepository) : ViewModel() {

    val allItems: LiveData<List<SetupItem>> = repository.allItems.asLiveData()

    fun insert(item: SetupItem) = viewModelScope.launch {
        repository.insert(item)
    }

    fun delete(item: SetupItem) = viewModelScope.launch {
        repository.delete(item)
    }

    fun deleteAll() = viewModelScope.launch {
        repository.deleteAll()
    }

    fun getItemsByCategory(category: String): LiveData<List<SetupItem>> {
        return repository.getItemsByCategory(category).asLiveData()
    }
}

class SetupViewModelFactory(private val repository: SetupRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(SetupViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return SetupViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

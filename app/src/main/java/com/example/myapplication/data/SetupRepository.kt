package com.example.myapplication.data

import kotlinx.coroutines.flow.Flow

class SetupRepository(private val setupDao: SetupDao) {
    val allItems: Flow<List<SetupItem>> = setupDao.getAllItems()

    suspend fun insert(item: SetupItem) {
        setupDao.insertItem(item)
    }

    suspend fun delete(item: SetupItem) {
        setupDao.deleteItem(item)
    }

    suspend fun deleteAll() {
        setupDao.deleteAll()
    }

    fun getItemsByCategory(category: String): Flow<List<SetupItem>> {
        return setupDao.getItemsByCategory(category)
    }
}

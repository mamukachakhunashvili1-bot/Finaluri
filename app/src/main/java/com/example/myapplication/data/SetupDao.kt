package com.example.myapplication.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface SetupDao {
    @Query("SELECT * FROM setup_items ORDER BY componentName ASC")
    fun getAllItems(): Flow<List<SetupItem>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertItem(item: SetupItem)

    @Delete
    suspend fun deleteItem(item: SetupItem)

    @Query("DELETE FROM setup_items")
    suspend fun deleteAll()

    @Query("SELECT * FROM setup_items WHERE category = :category")
    fun getItemsByCategory(category: String): Flow<List<SetupItem>>
}

package com.example.myapplication.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "setup_items")
data class SetupItem(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val componentName: String,
    val category: String, // CPU, GPU, RAM, Case
    val price: Double,
    val performanceRating: Int,
    val iconRes: Int
)

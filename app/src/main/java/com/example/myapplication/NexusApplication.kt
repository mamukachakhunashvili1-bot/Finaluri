package com.example.myapplication

import android.app.Application
import com.example.myapplication.data.SetupDatabase
import com.example.myapplication.data.SetupRepository

class NexusApplication : Application() {
    val database by lazy { SetupDatabase.getDatabase(this) }
    val repository by lazy { SetupRepository(database.setupDao()) }
}

package com.example.proyecto

import android.app.Application
import com.example.proyecto.data.local.AppDatabase
import com.example.proyecto.data.local.RoomDataRepository
import com.example.proyecto.viewmodel.AdoptaPetViewModelFactory

class AdoptaPetApplication : Application() {

    val database: AppDatabase by lazy {
        AppDatabase.getDatabase(this)
    }

    val repository: RoomDataRepository by lazy {
        RoomDataRepository(database.petDao(), database.shelterDao())
    }

    val viewModelFactory: AdoptaPetViewModelFactory by lazy {
        AdoptaPetViewModelFactory(
            petRepository = repository,
            shelterRepository = repository
        )
    }
}
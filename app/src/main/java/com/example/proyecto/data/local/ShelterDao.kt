package com.example.proyecto.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

@Dao
interface ShelterDao {
    @Query("SELECT * FROM shelters")
    suspend fun getAllShelters(): List<ShelterEntity>

    @Query("SELECT * FROM shelters WHERE id = :idShelter")
    suspend fun getShelterById(idShelter: Long): ShelterEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertShelter(shelter: ShelterEntity): Long

    @Update
    suspend fun updateShelter(shelter: ShelterEntity)

    @Query("DELETE FROM shelters WHERE id = :idShelter")
    suspend fun deleteShelterById(idShelter: Long)
}

package com.example.proyecto.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.proyecto.domain.model.AdoptionStatus
import com.example.proyecto.domain.model.Pet
import com.example.proyecto.domain.model.PetSize
import com.example.proyecto.domain.model.Species

@Entity(tableName = "pets")
data class PetEntity(
    @PrimaryKey(autoGenerate = true) val id: Long,
    val name: String,
    val species: Species,
    val ageYears: Int,
    val size: PetSize,
    val breed: String,
    val description: String,
    val photoUri: String?,
    val status: AdoptionStatus,
    val shelterId: Long
)

fun PetEntity.toDomain(): Pet {
    return Pet(
        id = id,
        name = name,
        species = species,
        ageYears = ageYears,
        size = size,
        breed = breed,
        description = description,
        photoUri = photoUri,
        status = status,
        shelterId = shelterId
    )
}

fun Pet.toEntity(): PetEntity {
    return PetEntity(
        id = id,
        name = name,
        species = species,
        ageYears = ageYears,
        size = size,
        breed = breed,
        description = description,
        photoUri = photoUri,
        status = status,
        shelterId = shelterId
    )
}

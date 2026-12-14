package com.example.proyecto.data.local

import com.example.proyecto.domain.model.Pet
import com.example.proyecto.domain.model.Shelter
import com.example.proyecto.domain.repository.PetRepository
import com.example.proyecto.domain.repository.ShelterRepository

class RoomDataRepository(
    private val petDao: PetDao,
    private val shelterDao: ShelterDao
) : PetRepository, ShelterRepository {

    override suspend fun getPets(): List<Pet> {
        return petDao.getAllPets().map { it.toDomain() }
    }

    override suspend fun getPetById(id: Long): Pet? {
        return petDao.getPetById(id)?.toDomain()
    }

    override suspend fun addPet(pet: Pet): Long {
        return petDao.insertPet(pet.copy(id = 0L).toEntity())
    }

    override suspend fun updatePet(pet: Pet) {
        petDao.updatePet(pet.toEntity())
    }

    override suspend fun deletePet(id: Long) {
        petDao.deletePetById(id)
    }

    override suspend fun getShelters(): List<Shelter> {
        return shelterDao.getAllShelters().map { it.toDomain() }
    }

    override suspend fun getShelterById(id: Long): Shelter? {
        return shelterDao.getShelterById(id)?.toDomain()
    }

    override suspend fun addShelter(shelter: Shelter): Long {
        return shelterDao.insertShelter(shelter.copy(id = 0L).toEntity())
    }

    override suspend fun updateShelter(shelter: Shelter) {
        shelterDao.updateShelter(shelter.toEntity())
    }

    override suspend fun deleteShelter(id: Long) {
        shelterDao.deleteShelterById(id)
    }
}

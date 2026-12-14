package com.example.proyecto.data.local

import androidx.room.TypeConverter
import com.example.proyecto.domain.model.AdoptionStatus
import com.example.proyecto.domain.model.PetSize
import com.example.proyecto.domain.model.Species

class Converters {
    @TypeConverter
    fun fromSpecies(value: Species?): String? {
        return value?.name
    }

    @TypeConverter
    fun toSpecies(value: String?): Species? {
        return value?.let { Species.valueOf(it) }
    }

    @TypeConverter
    fun fromPetSize(value: PetSize?): String? {
        return value?.name
    }

    @TypeConverter
    fun toPetSize(value: String?): PetSize? {
        return value?.let { PetSize.valueOf(it) }
    }

    @TypeConverter
    fun fromAdoptionStatus(value: AdoptionStatus?): String? {
        return value?.name
    }

    @TypeConverter
    fun toAdoptionStatus(value: String?): AdoptionStatus? {
        return value?.let { AdoptionStatus.valueOf(it) }
    }
}

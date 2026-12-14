package com.example.proyecto.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.proyecto.domain.model.GeoPoint
import com.example.proyecto.domain.model.Shelter

@Entity(tableName = "shelters")
data class ShelterEntity(
    @PrimaryKey(autoGenerate = true) val id: Long,
    val name: String,
    val phone: String,
    val address: String,
    val latitude: Double,
    val longitude: Double
)

fun ShelterEntity.toDomain(): Shelter {
    return Shelter(
        id = id,
        name = name,
        phone = phone,
        address = address,
        location = GeoPoint(latitude, longitude)
    )
}

fun Shelter.toEntity(): ShelterEntity {
    return ShelterEntity(
        id = id,
        name = name,
        phone = phone,
        address = address,
        latitude = location.latitude,
        longitude = location.longitude
    )
}

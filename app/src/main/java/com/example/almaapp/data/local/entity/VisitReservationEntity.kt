package com.example.almaapp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.almaapp.domain.model.VisitReservation

@Entity(tableName = "visit_reservations")
data class VisitReservationEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val fullName: String,
    val idNumber: String,
    val email: String,
    val institution: String,
    val visitDate: String,
    val visitType: String,
    val visitorCount: Int,
    val notes: String,
    val createdAt: Long,
    val status: String
)

fun VisitReservationEntity.toDomain(): VisitReservation {
    return VisitReservation(
        id = id,
        fullName = fullName,
        idNumber = idNumber,
        email = email,
        institution = institution,
        visitDate = visitDate,
        visitType = visitType,
        visitorCount = visitorCount,
        notes = notes,
        createdAt = createdAt,
        status = status
    )
}

fun VisitReservation.toEntity(): VisitReservationEntity {
    return VisitReservationEntity(
        id = id,
        fullName = fullName,
        idNumber = idNumber,
        email = email,
        institution = institution,
        visitDate = visitDate,
        visitType = visitType,
        visitorCount = visitorCount,
        notes = notes,
        createdAt = createdAt,
        status = status
    )
}

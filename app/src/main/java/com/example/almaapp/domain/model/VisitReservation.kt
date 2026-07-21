package com.example.almaapp.domain.model

data class VisitReservation(
    val id: Long = 0,
    val fullName: String,
    val idNumber: String,
    val email: String,
    val institution: String,
    val visitDate: String,
    val visitType: String,
    val visitorCount: Int,
    val notes: String = "",
    val createdAt: Long = System.currentTimeMillis(),
    val status: String = "Confirmada"
)

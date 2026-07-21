package com.example.almaapp.domain.usecase

import com.example.almaapp.domain.model.VisitReservation
import com.example.almaapp.domain.repository.AlmaRepository
import kotlinx.coroutines.flow.Flow

class GetVisitReservationsUseCase(private val repository: AlmaRepository) {
    operator fun invoke(): Flow<List<VisitReservation>> {
        return repository.getAllVisitReservations()
    }
}

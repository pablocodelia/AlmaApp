package com.example.almaapp.domain.usecase

import com.example.almaapp.domain.repository.AlmaRepository

class CancelVisitReservationUseCase(private val repository: AlmaRepository) {
    suspend operator fun invoke(id: Long) {
        repository.cancelVisitReservation(id)
    }
}

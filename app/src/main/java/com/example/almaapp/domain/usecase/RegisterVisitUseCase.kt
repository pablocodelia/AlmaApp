package com.example.almaapp.domain.usecase

import com.example.almaapp.domain.model.VisitReservation
import com.example.almaapp.domain.repository.AlmaRepository

class RegisterVisitUseCase(private val repository: AlmaRepository) {

    suspend operator fun invoke(
        fullName: String,
        idNumber: String,
        email: String,
        institution: String,
        visitDate: String,
        visitType: String,
        visitorCount: Int,
        notes: String
    ): Result<Long> {
        if (fullName.isBlank()) {
            return Result.failure(IllegalArgumentException("El nombre completo es obligatorio."))
        }
        if (idNumber.isBlank()) {
            return Result.failure(IllegalArgumentException("El RUN/Pasaporte es obligatorio."))
        }
        if (email.isBlank() || !email.contains("@") || !email.contains(".")) {
            return Result.failure(IllegalArgumentException("Ingrese un correo electrónico válido."))
        }
        if (visitDate.isBlank()) {
            return Result.failure(IllegalArgumentException("Debe seleccionar una fecha para la visita."))
        }
        if (visitorCount <= 0 || visitorCount > 40) {
            return Result.failure(IllegalArgumentException("La cantidad de asistentes debe ser entre 1 y 40 personas."))
        }

        val reservation = VisitReservation(
            fullName = fullName.trim(),
            idNumber = idNumber.trim(),
            email = email.trim(),
            institution = institution.trim().ifEmpty { "Particular / Independiente" },
            visitDate = visitDate.trim(),
            visitType = visitType,
            visitorCount = visitorCount,
            notes = notes.trim()
        )

        return repository.saveVisitReservation(reservation)
    }
}

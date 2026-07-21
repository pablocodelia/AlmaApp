package com.example.almaapp.domain.usecase

import com.example.almaapp.domain.model.VisitReservation
import com.example.almaapp.domain.repository.AlmaRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class RegisterVisitUseCaseTest {

    private lateinit var repository: AlmaRepository
    private lateinit var useCase: RegisterVisitUseCase

    @Before
    fun setUp() {
        repository = mockk(relaxed = true)
        useCase = RegisterVisitUseCase(repository)
    }

    @Test
    fun givenEmptyName_whenRegisterVisit_thenReturnsFailure() = runTest {
        val result = useCase(
            fullName = "   ",
            idNumber = "12345678-9",
            email = "pablo@example.com",
            institution = "UNIACC",
            visitDate = "2026-10-15",
            visitType = "Público General",
            visitorCount = 2,
            notes = "Ninguna"
        )

        assertTrue(result.isFailure)
        assertEquals("El nombre completo es obligatorio.", result.exceptionOrNull()?.message)
    }

    @Test
    fun givenInvalidEmail_whenRegisterVisit_thenReturnsFailure() = runTest {
        val result = useCase(
            fullName = "Pablo Codelia",
            idNumber = "12345678-9",
            email = "pablo.sin.arroba",
            institution = "UNIACC",
            visitDate = "2026-10-15",
            visitType = "Público General",
            visitorCount = 2,
            notes = "Ninguna"
        )

        assertTrue(result.isFailure)
        assertEquals("Ingrese un correo electrónico válido.", result.exceptionOrNull()?.message)
    }

    @Test
    fun givenInvalidVisitorCount_whenRegisterVisit_thenReturnsFailure() = runTest {
        val result = useCase(
            fullName = "Pablo Codelia",
            idNumber = "12345678-9",
            email = "pablo@example.com",
            institution = "UNIACC",
            visitDate = "2026-10-15",
            visitType = "Público General",
            visitorCount = 0,
            notes = "Ninguna"
        )

        assertTrue(result.isFailure)
        assertEquals("La cantidad de asistentes debe ser entre 1 y 40 personas.", result.exceptionOrNull()?.message)
    }

    @Test
    fun givenValidData_whenRegisterVisit_thenCallsRepositoryAndReturnsSuccess() = runTest {
        coEvery { repository.saveVisitReservation(any()) } returns Result.success(101L)

        val result = useCase(
            fullName = "Pablo Codelia",
            idNumber = "12345678-9",
            email = "pablo@example.com",
            institution = "UNIACC",
            visitDate = "2026-10-15",
            visitType = "Público General",
            visitorCount = 4,
            notes = "Delegación estudiantil"
        )

        assertTrue(result.isSuccess)
        assertEquals(101L, result.getOrNull())
        coVerify(exactly = 1) { repository.saveVisitReservation(any()) }
    }
}

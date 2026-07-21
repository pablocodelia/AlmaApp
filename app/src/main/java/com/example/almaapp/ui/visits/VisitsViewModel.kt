package com.example.almaapp.ui.visits

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.almaapp.domain.model.VisitReservation
import com.example.almaapp.domain.usecase.CancelVisitReservationUseCase
import com.example.almaapp.domain.usecase.GetVisitReservationsUseCase
import com.example.almaapp.domain.usecase.RegisterVisitUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class VisitFormState(
    val fullName: String = "",
    val idNumber: String = "",
    val email: String = "",
    val institution: String = "",
    val visitDate: String = "2026-10-15",
    val visitType: String = "Público General",
    val visitorCount: Int = 1,
    val notes: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val successMessage: String? = null
)

class VisitsViewModel(
    private val registerVisitUseCase: RegisterVisitUseCase,
    private val getVisitReservationsUseCase: GetVisitReservationsUseCase,
    private val cancelVisitReservationUseCase: CancelVisitReservationUseCase
) : ViewModel() {

    private val _formState = MutableStateFlow(VisitFormState())
    val formState: StateFlow<VisitFormState> = _formState.asStateFlow()

    val reservations: StateFlow<List<VisitReservation>> = getVisitReservationsUseCase()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun onFullNameChanged(value: String) { _formState.value = _formState.value.copy(fullName = value, errorMessage = null) }
    fun onIdNumberChanged(value: String) { _formState.value = _formState.value.copy(idNumber = value, errorMessage = null) }
    fun onEmailChanged(value: String) { _formState.value = _formState.value.copy(email = value, errorMessage = null) }
    fun onInstitutionChanged(value: String) { _formState.value = _formState.value.copy(institution = value) }
    fun onVisitDateChanged(value: String) { _formState.value = _formState.value.copy(visitDate = value, errorMessage = null) }
    fun onVisitTypeChanged(value: String) { _formState.value = _formState.value.copy(visitType = value) }
    fun onVisitorCountChanged(value: Int) { _formState.value = _formState.value.copy(visitorCount = value, errorMessage = null) }
    fun onNotesChanged(value: String) { _formState.value = _formState.value.copy(notes = value) }

    fun submitForm() {
        val current = _formState.value
        _formState.value = current.copy(isLoading = true, errorMessage = null, successMessage = null)

        viewModelScope.launch {
            val result = registerVisitUseCase(
                fullName = current.fullName,
                idNumber = current.idNumber,
                email = current.email,
                institution = current.institution,
                visitDate = current.visitDate,
                visitType = current.visitType,
                visitorCount = current.visitorCount,
                notes = current.notes
            )

            result.onSuccess { id ->
                _formState.value = VisitFormState(
                    successMessage = "¡Reserva N° #$id registrada exitosamente en base de datos local Room!"
                )
            }.onFailure { exception ->
                _formState.value = current.copy(
                    isLoading = false,
                    errorMessage = exception.message ?: "Ocurrió un error al procesar la reserva."
                )
            }
        }
    }

    fun cancelReservation(id: Long) {
        viewModelScope.launch {
            cancelVisitReservationUseCase(id)
        }
    }

    fun clearMessages() {
        _formState.value = _formState.value.copy(errorMessage = null, successMessage = null)
    }
}

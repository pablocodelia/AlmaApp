package com.example.almaapp.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.almaapp.domain.usecase.DashboardData
import com.example.almaapp.domain.usecase.GetHomeDashboardUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class HomeUiState {
    object Loading : HomeUiState()
    data class Success(val dashboardData: DashboardData) : HomeUiState()
    data class Error(val message: String) : HomeUiState()
}

class HomeViewModel(
    private val getHomeDashboardUseCase: GetHomeDashboardUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadDashboard()
    }

    fun loadDashboard() {
        viewModelScope.launch {
            _uiState.value = HomeUiState.Loading
            val result = getHomeDashboardUseCase()
            result.onSuccess { data ->
                _uiState.value = HomeUiState.Success(data)
            }.onFailure { exception ->
                _uiState.value = HomeUiState.Error(exception.message ?: "Error al cargar datos del tablero.")
            }
        }
    }
}

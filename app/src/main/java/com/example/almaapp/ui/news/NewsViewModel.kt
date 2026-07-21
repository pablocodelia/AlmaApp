package com.example.almaapp.ui.news

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.almaapp.domain.model.NewsArticle
import com.example.almaapp.domain.repository.AlmaRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class NewsUiState {
    object Loading : NewsUiState()
    data class Success(val articles: List<NewsArticle>) : NewsUiState()
    data class DetailSuccess(val article: NewsArticle) : NewsUiState()
    data class Error(val message: String) : NewsUiState()
}

class NewsViewModel(
    private val repository: AlmaRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<NewsUiState>(NewsUiState.Loading)
    val uiState: StateFlow<NewsUiState> = _uiState.asStateFlow()

    init {
        loadNews()
    }

    fun loadNews() {
        viewModelScope.launch {
            _uiState.value = NewsUiState.Loading
            try {
                val newsList = repository.getNewsArticles()
                _uiState.value = NewsUiState.Success(newsList)
            } catch (e: Exception) {
                _uiState.value = NewsUiState.Error(e.message ?: "Error al obtener artículos.")
            }
        }
    }

    fun loadArticleDetail(articleId: String) {
        viewModelScope.launch {
            _uiState.value = NewsUiState.Loading
            val article = repository.getNewsArticleById(articleId)
            if (article != null) {
                _uiState.value = NewsUiState.DetailSuccess(article)
            } else {
                _uiState.value = NewsUiState.Error("No se encontró el artículo seleccionado.")
            }
        }
    }
}

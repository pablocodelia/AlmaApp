package com.example.almaapp.domain.repository

import com.example.almaapp.domain.model.NewsArticle
import com.example.almaapp.domain.model.VisitReservation
import com.example.almaapp.domain.model.WeatherInfo
import kotlinx.coroutines.flow.Flow

interface AlmaRepository {
    suspend fun getWeatherInfo(): WeatherInfo
    suspend fun getNewsArticles(): List<NewsArticle>
    suspend fun getNewsArticleById(id: String): NewsArticle?
    suspend fun saveVisitReservation(reservation: VisitReservation): Result<Long>
    fun getAllVisitReservations(): Flow<List<VisitReservation>>
    suspend fun cancelVisitReservation(id: Long)
    suspend fun saveUserSessionToken(token: String)
    suspend fun getUserSessionToken(): String?
}

package com.example.almaapp.domain.usecase

import com.example.almaapp.domain.model.NewsArticle
import com.example.almaapp.domain.model.WeatherInfo
import com.example.almaapp.domain.repository.AlmaRepository

data class DashboardData(
    val weather: WeatherInfo,
    val topNews: List<NewsArticle>
)

class GetHomeDashboardUseCase(private val repository: AlmaRepository) {
    suspend operator fun invoke(): Result<DashboardData> {
        return try {
            val weather = repository.getWeatherInfo()
            val news = repository.getNewsArticles().take(3)
            Result.success(DashboardData(weather = weather, topNews = news))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

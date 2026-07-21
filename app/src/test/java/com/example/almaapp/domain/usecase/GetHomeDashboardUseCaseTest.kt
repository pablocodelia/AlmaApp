package com.example.almaapp.domain.usecase

import com.example.almaapp.domain.model.NewsArticle
import com.example.almaapp.domain.model.WeatherInfo
import com.example.almaapp.domain.repository.AlmaRepository
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class GetHomeDashboardUseCaseTest {

    private lateinit var repository: AlmaRepository
    private lateinit var useCase: GetHomeDashboardUseCase

    @Before
    fun setUp() {
        repository = mockk()
        useCase = GetHomeDashboardUseCase(repository)
    }

    @Test
    fun whenGetHomeDashboard_thenReturnsWeatherAndTopNews() = runTest {
        val mockWeather = WeatherInfo(
            temperatureCelsius = -5.0,
            humidityPercent = 10,
            windSpeedKmH = 40.0,
            uvIndex = 12,
            pressureHpa = 550.0,
            statusDescription = "Despejado",
            lastUpdated = "Ahora"
        )
        val mockNews = listOf(
            NewsArticle("1", "Title 1", "Sum 1", "Content 1", "Cat 1", "url", "2026", 2),
            NewsArticle("2", "Title 2", "Sum 2", "Content 2", "Cat 2", "url", "2026", 3),
            NewsArticle("3", "Title 3", "Sum 3", "Content 3", "Cat 3", "url", "2026", 4),
            NewsArticle("4", "Title 4", "Sum 4", "Content 4", "Cat 4", "url", "2026", 5)
        )

        coEvery { repository.getWeatherInfo() } returns mockWeather
        coEvery { repository.getNewsArticles() } returns mockNews

        val result = useCase()

        assertTrue(result.isSuccess)
        val data = result.getOrThrow()
        assertEquals(-5.0, data.weather.temperatureCelsius, 0.01)
        assertEquals(3, data.topNews.size) // Only takes top 3
        assertEquals("Title 1", data.topNews[0].title)
    }
}

package com.example.almaapp.domain.model

data class WeatherInfo(
    val temperatureCelsius: Double,
    val humidityPercent: Int,
    val windSpeedKmH: Double,
    val uvIndex: Int,
    val pressureHpa: Double,
    val statusDescription: String,
    val lastUpdated: String
)

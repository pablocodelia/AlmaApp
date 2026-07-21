package com.example.almaapp.domain.model

data class NewsArticle(
    val id: String,
    val title: String,
    val summary: String,
    val content: String,
    val category: String,
    val imageUrl: String,
    val publishDate: String,
    val readTimeMinutes: Int
)

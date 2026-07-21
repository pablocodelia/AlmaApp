package com.example.almaapp.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Newspaper
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String, val icon: ImageVector? = null) {
    object Home : Screen("home", "Inicio", Icons.Default.Home)
    object News : Screen("news", "Divulgación", Icons.Default.Newspaper)
    object Visits : Screen("visits", "Visitas", Icons.Default.DateRange)
    object About : Screen("about", "Observatorio", Icons.Default.Info)
    object NewsDetail : Screen("news_detail/{newsId}", "Noticia ALMA") {
        fun createRoute(newsId: String) = "news_detail/$newsId"
    }
}

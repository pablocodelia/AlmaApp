package com.example.almaapp

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.almaapp.ui.about.AboutScreen
import com.example.almaapp.ui.components.AlmaBottomNavigationBar
import com.example.almaapp.ui.components.AlmaHeaderBar
import com.example.almaapp.ui.home.HomeScreen
import com.example.almaapp.ui.home.HomeViewModel
import com.example.almaapp.ui.navigation.Screen
import com.example.almaapp.ui.news.NewsDetailScreen
import com.example.almaapp.ui.news.NewsScreen
import com.example.almaapp.ui.news.NewsViewModel
import com.example.almaapp.ui.visits.VisitsScreen
import com.example.almaapp.ui.visits.VisitsViewModel

@Composable
fun MainNavigation(
    homeViewModel: HomeViewModel,
    newsViewModel: NewsViewModel,
    visitsViewModel: VisitsViewModel
) {
    var currentRoute by remember { mutableStateOf(Screen.Home.route) }
    var selectedNewsId by remember { mutableStateOf<String?>(null) }

    Scaffold(
        topBar = { AlmaHeaderBar() },
        bottomBar = {
            AlmaBottomNavigationBar(
                currentRoute = currentRoute,
                onNavigate = { route ->
                    currentRoute = route
                    selectedNewsId = null
                }
            )
        }
    ) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues)) {
            if (selectedNewsId != null) {
                NewsDetailScreen(
                    newsId = selectedNewsId!!,
                    viewModel = newsViewModel,
                    onBackClick = { selectedNewsId = null }
                )
            } else {
                when (currentRoute) {
                    Screen.Home.route -> {
                        HomeScreen(
                            viewModel = homeViewModel,
                            onNavigateToNews = { currentRoute = Screen.News.route },
                            onNavigateToNewsDetail = { newsId -> selectedNewsId = newsId },
                            onNavigateToVisits = { currentRoute = Screen.Visits.route },
                            onNavigateToAbout = { currentRoute = Screen.About.route }
                        )
                    }
                    Screen.News.route -> {
                        NewsScreen(
                            viewModel = newsViewModel,
                            onArticleClick = { newsId -> selectedNewsId = newsId }
                        )
                    }
                    Screen.Visits.route -> {
                        VisitsScreen(viewModel = visitsViewModel)
                    }
                    Screen.About.route -> {
                        AboutScreen()
                    }
                }
            }
        }
    }
}

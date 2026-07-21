package com.example.almaapp

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.example.almaapp.di.AppModule
import com.example.almaapp.theme.AlmaAppTheme
import com.example.almaapp.ui.home.HomeViewModel
import com.example.almaapp.ui.news.NewsViewModel
import com.example.almaapp.ui.visits.VisitsViewModel

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val appModule = AppModule.getInstance(this)

        val homeViewModel = HomeViewModel(appModule.getHomeDashboardUseCase)
        val newsViewModel = NewsViewModel(appModule.repository)
        val visitsViewModel = VisitsViewModel(
            registerVisitUseCase = appModule.registerVisitUseCase,
            getVisitReservationsUseCase = appModule.getVisitReservationsUseCase,
            cancelVisitReservationUseCase = appModule.cancelVisitReservationUseCase
        )

        setContent {
            CompositionLocalProvider(
                LocalLifecycleOwner provides this
            ) {
                AlmaAppTheme {
                    Surface(
                        modifier = Modifier.fillMaxSize(),
                        color = MaterialTheme.colorScheme.background
                    ) {
                        MainNavigation(
                            homeViewModel = homeViewModel,
                            newsViewModel = newsViewModel,
                            visitsViewModel = visitsViewModel
                        )
                    }
                }
            }
        }
    }
}

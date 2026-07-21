package com.example.almaapp.di

import android.content.Context
import com.example.almaapp.data.local.AlmaDatabase
import com.example.almaapp.data.repository.AlmaRepositoryImpl
import com.example.almaapp.data.security.EncryptedUserPreferences
import com.example.almaapp.domain.repository.AlmaRepository
import com.example.almaapp.domain.usecase.CancelVisitReservationUseCase
import com.example.almaapp.domain.usecase.GetHomeDashboardUseCase
import com.example.almaapp.domain.usecase.GetVisitReservationsUseCase
import com.example.almaapp.domain.usecase.RegisterVisitUseCase

class AppModule private constructor(context: Context) {

    private val database = AlmaDatabase.getInstance(context)
    private val encryptedPrefs = EncryptedUserPreferences(context)

    val repository: AlmaRepository by lazy {
        AlmaRepositoryImpl(
            visitReservationDao = database.visitReservationDao(),
            encryptedUserPreferences = encryptedPrefs
        )
    }

    val getHomeDashboardUseCase by lazy { GetHomeDashboardUseCase(repository) }
    val registerVisitUseCase by lazy { RegisterVisitUseCase(repository) }
    val getVisitReservationsUseCase by lazy { GetVisitReservationsUseCase(repository) }
    val cancelVisitReservationUseCase by lazy { CancelVisitReservationUseCase(repository) }

    companion object {
        @Volatile
        private var INSTANCE: AppModule? = null

        fun getInstance(context: Context): AppModule {
            return INSTANCE ?: synchronized(this) {
                val instance = AppModule(context.applicationContext)
                INSTANCE = instance
                instance
            }
        }
    }
}

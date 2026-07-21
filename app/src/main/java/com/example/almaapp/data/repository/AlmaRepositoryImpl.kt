package com.example.almaapp.data.repository

import com.example.almaapp.data.local.dao.VisitReservationDao
import com.example.almaapp.data.local.entity.toDomain
import com.example.almaapp.data.local.entity.toEntity
import com.example.almaapp.data.security.EncryptedUserPreferences
import com.example.almaapp.domain.model.NewsArticle
import com.example.almaapp.domain.model.VisitReservation
import com.example.almaapp.domain.model.WeatherInfo
import com.example.almaapp.domain.repository.AlmaRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class AlmaRepositoryImpl(
    private val visitReservationDao: VisitReservationDao,
    private val encryptedUserPreferences: EncryptedUserPreferences
) : AlmaRepository {

    override suspend fun getWeatherInfo(): WeatherInfo {
        return WeatherInfo(
            temperatureCelsius = -3.2,
            humidityPercent = 11,
            windSpeedKmH = 34.5,
            uvIndex = 11,
            pressureHpa = 554.2,
            statusDescription = "Cielo Extremadamente Despejado - Ventanas Radioastronómicas Abiertas",
            lastUpdated = "Hace 5 minutos (Llano de Chajnantor, 5.000m.s.n.m.)"
        )
    }

    override suspend fun getNewsArticles(): List<NewsArticle> {
        return listOf(
            NewsArticle(
                id = "alma-news-001",
                title = "ALMA capta imagen inédita del disco protoplanetario alrededor de HL Tauri",
                summary = "El interferómetro ALMA revela finos anillos de polvo donde nacen nuevos planetas a 450 años luz de la Tierra.",
                content = "Mediante sus 66 antenas de alta precisión ubicadas en el Llano de Chajnantor, el Observatorio ALMA ha capturado detalles astronómicos sin precedentes. Los surcos concéntricos observados en la nube de gas y polvo sugieren claramente la presencia de protoplanetas en proceso de acreción de masa.",
                category = "Descubrimiento",
                imageUrl = "https://images.unsplash.com/photo-1506703719100-a0f3a48c0f86",
                publishDate = "18 de Julio, 2026",
                readTimeMinutes = 4
            ),
            NewsArticle(
                id = "alma-news-002",
                title = "Detección de moléculas orgánicas complejas en una galaxia con brote estelar",
                summary = "Radioastrónomos confirman la presencia de cianuro de hidrógeno y metanol en el corazón de NGC 253.",
                content = "Un equipo internacional de astrofísicos utilizando las bandas 6 y 7 de ALMA ha mapeado la distribución de moléculas orgánicas prebióticas en el medio interestelar de la Galaxia de la Moneda de Plata, marcando un hito en la astrobiología moderna.",
                category = "Astroquímica",
                imageUrl = "https://images.unsplash.com/photo-1451187580459-43490279c0fa",
                publishDate = "12 de Julio, 2026",
                readTimeMinutes = 6
            ),
            NewsArticle(
                id = "alma-news-003",
                title = "Avanza el mantenimiento anual de los transportadores gigantes Otto y Lore",
                summary = "Los camiones de 28 ruedas encargados de reconfigurar la red de antenas completan inspección técnica.",
                content = "Otto y Lore son los dos vehículos customizados capaces de transportar antenas de 115 toneladas a lo largo de 15 kilómetros de terreno desértico andino, permitiendo cambiar la resolución del telescopio desde 150 metros hasta 16 kilómetros.",
                category = "Tecnología e Infraestructura",
                imageUrl = "https://images.unsplash.com/photo-1518709268805-4e9042af9f23",
                publishDate = "05 de Julio, 2026",
                readTimeMinutes = 3
            )
        )
    }

    override suspend fun getNewsArticleById(id: String): NewsArticle? {
        return getNewsArticles().find { it.id == id }
    }

    override suspend fun saveVisitReservation(reservation: VisitReservation): Result<Long> {
        return try {
            val entity = reservation.toEntity()
            val id = visitReservationDao.insertReservation(entity)
            Result.success(id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun getAllVisitReservations(): Flow<List<VisitReservation>> {
        return visitReservationDao.getAllReservations().map { list ->
            list.map { it.toDomain() }
        }
    }

    override suspend fun cancelVisitReservation(id: Long) {
        visitReservationDao.deleteReservationById(id)
    }

    override suspend fun saveUserSessionToken(token: String) {
        encryptedUserPreferences.saveSessionToken(token)
    }

    override suspend fun getUserSessionToken(): String? {
        return encryptedUserPreferences.getSessionToken()
    }
}

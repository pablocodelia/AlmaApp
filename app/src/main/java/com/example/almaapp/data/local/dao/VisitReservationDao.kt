package com.example.almaapp.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.almaapp.data.local.entity.VisitReservationEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface VisitReservationDao {

    @Query("SELECT * FROM visit_reservations ORDER BY createdAt DESC")
    fun getAllReservations(): Flow<List<VisitReservationEntity>>

    @Query("SELECT * FROM visit_reservations WHERE id = :id LIMIT 1")
    suspend fun getReservationById(id: Long): VisitReservationEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReservation(reservation: VisitReservationEntity): Long

    @Query("DELETE FROM visit_reservations WHERE id = :id")
    suspend fun deleteReservationById(id: Long): Int
}




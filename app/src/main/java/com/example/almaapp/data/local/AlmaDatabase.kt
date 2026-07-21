package com.example.almaapp.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.almaapp.data.local.dao.VisitReservationDao
import com.example.almaapp.data.local.entity.VisitReservationEntity

@Database(entities = [VisitReservationEntity::class], version = 1, exportSchema = false)
abstract class AlmaDatabase : RoomDatabase() {

    abstract fun visitReservationDao(): VisitReservationDao

    companion object {
        @Volatile
        private var INSTANCE: AlmaDatabase? = null

        fun getInstance(context: Context): AlmaDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AlmaDatabase::class.java,
                    "alma_observatory_db"
                ).fallbackToDestructiveMigration().build()
                INSTANCE = instance
                instance
            }
        }
    }
}

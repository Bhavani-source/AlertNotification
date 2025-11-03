package com.example.alertnotificationsapp.model

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface FraudAlertDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAlert(alert: FraudAlert) :Long

    @Query("SELECT * FROM fraud_alerts ORDER BY timestamp DESC")
    fun getAllAlerts() : Flow<List<FraudAlert>>
}
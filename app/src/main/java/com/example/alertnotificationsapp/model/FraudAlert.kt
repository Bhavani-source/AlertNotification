package com.example.alertnotificationsapp.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "fraud_alerts")
data class FraudAlert(
    @PrimaryKey val alertId : String,
    val title : String,
    val message : String,
    val timestamp :Long = System.currentTimeMillis()
    )

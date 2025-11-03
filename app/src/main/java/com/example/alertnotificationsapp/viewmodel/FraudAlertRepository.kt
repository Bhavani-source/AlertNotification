package com.example.alertnotificationsapp.viewmodel

import com.example.alertnotificationsapp.model.FraudAlert
import com.example.alertnotificationsapp.model.FraudAlertDao
import javax.inject.Inject


class FraudAlertRepository @Inject constructor(private val dao : FraudAlertDao) {
    val allAlerts = dao.getAllAlerts()

    suspend fun addAlertIfNew(alert: FraudAlert) : Boolean{
        return dao.insertAlert(alert) != -1L
    }
}
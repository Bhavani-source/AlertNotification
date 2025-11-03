package com.example.alertnotificationsapp.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.alertnotificationsapp.model.FraudAlert
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FraudAlertViewModel @Inject constructor(private val repository: FraudAlertRepository)
    : ViewModel() {

        val alerts = repository.allAlerts.asLiveData()

    fun handleFraudAlert(context : Context, alert: FraudAlert){

        viewModelScope.launch {
            val isNew = repository.addAlertIfNew(alert)
            if (isNew) {
            NotificationHelper.showFraudAlertNotification(context, alert)
            }
        }
    }
}
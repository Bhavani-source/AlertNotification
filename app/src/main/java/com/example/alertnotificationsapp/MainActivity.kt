package com.example.alertnotificationsapp

import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.lifecycle.lifecycleScope
import com.example.alertnotificationsapp.model.FraudAlert
import com.example.alertnotificationsapp.view.FraudAlertScreen
import com.example.alertnotificationsapp.viewmodel.FraudAlertViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import android.Manifest

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val viewModel :FraudAlertViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
          FraudAlertScreen(viewModel)
        }

        lifecycleScope.launch {
            delay(1000)
            val alert = FraudAlert(
                alertId = "TXN_${System.currentTimeMillis()}",
                title = "suspicious Transcation",
                message = "3000 spent on your card at XYZ Store."
            )
            viewModel.handleFraudAlert(this@MainActivity, alert)
        }
    }

    override fun onStart() {
        super.onStart()
        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU){
            if (checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED){
                requestPermissions(arrayOf(Manifest.permission.POST_NOTIFICATIONS),101)
            }
        }

    }
    override fun onResume() {
        super.onResume()
    }
}

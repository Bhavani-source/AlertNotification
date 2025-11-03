package com.example.alertnotificationsapp.view

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.alertnotificationsapp.model.FraudAlert
import com.example.alertnotificationsapp.viewmodel.FraudAlertViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FraudAlertScreen(viewModel: FraudAlertViewModel) {
    val alerts by viewModel.alerts.observeAsState(emptyList())
    Scaffold(topBar = { TopAppBar(title = { Text("Fraud Alerts") }) }){  paddingValues ->
        LazyColumn(modifier = Modifier.padding(paddingValues)) {
            items(alerts){ alert ->
                FraudAlertItem(alert)
            }
        }

    }
}

@Composable
fun FraudAlertItem(alert : FraudAlert){
    Card(modifier = Modifier.fillMaxWidth().padding(8.dp),
        elevation = CardDefaults.cardElevation(4.dp)){
        Column(modifier = Modifier.padding(16.dp)) {
            Text(alert.alertId, fontWeight = FontWeight.Bold)
            Text(alert.title, fontWeight = FontWeight.Bold)
            Text(alert.message)
            Text(SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault())
                .format(Date(alert.timestamp)),
                fontSize = 12.sp,
                color = Color.Gray
            )
        }
    }
}
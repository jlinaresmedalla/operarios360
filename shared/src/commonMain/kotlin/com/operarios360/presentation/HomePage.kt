package com.operarios360.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomePage() {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Operarios 360") })
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            Text(text = "Welcome to Operarios 360", style = MaterialTheme.typography.h5)
            Spacer(modifier = Modifier.height(16.dp))
            // Here you can add a list of job listings
            Text(text = "Job Listings will be displayed here.")
        }
    }
}
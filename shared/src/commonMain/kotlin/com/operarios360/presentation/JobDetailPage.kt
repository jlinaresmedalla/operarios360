package com.operarios360.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.operarios360.domain.model.Job

@Composable
fun JobDetailPage(job: Job) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text(text = job.title) })
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            Text(text = "Job Title: ${job.title}", style = MaterialTheme.typography.h5)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Description: ${job.description}", style = MaterialTheme.typography.body1)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Requirements: ${job.requirements}", style = MaterialTheme.typography.body2)
        }
    }
}
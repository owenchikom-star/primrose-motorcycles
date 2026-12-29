package com.owen.shared.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.owen.shared.model.SharedJobCard

@Composable
fun JobCardListScreen(
    jobs: List<SharedJobCard>,
    onJobClick: (SharedJobCard) -> Unit,
) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Primrose Motorcycles", style = MaterialTheme.typography.headlineMedium)
        Text("Job Cards (${jobs.size})", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(16.dp))

        if (jobs.isEmpty()) {
            Text("No job cards yet")
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(jobs, key = { it.id }) { job ->
                    Card(
                        modifier = Modifier.fillMaxWidth()
                            .clickable { onJobClick(job) }
                    ) {
                        Column(Modifier.padding(16.dp)) {
                            Text("${job.jobNumber}  •  ${job.status}",
                                style = MaterialTheme.typography.titleMedium)
                            Text(job.customerName.ifBlank { "-" })
                            Text("${job.bikeModel}  ${job.bikeReg}")
                        }
                    }
                }
            }
        }
    }
}

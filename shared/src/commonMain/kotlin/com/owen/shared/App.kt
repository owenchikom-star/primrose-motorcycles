package com.owen.shared

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import com.owen.shared.model.JobCardDao
import com.owen.shared.model.SharedJobCard
import com.owen.shared.ui.JobCardListScreen
import com.owen.shared.ui.JobCardScreen
import kotlinx.coroutines.launch
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class)
@Composable
fun App(dao: JobCardDao) {
    val jobs by dao.getAll("germiston_main").collectAsState(initial = emptyList())
    var selected by remember { mutableStateOf<SharedJobCard?>(null) }
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        if (dao.count("germiston_main") == 0) {
            dao.insertAll(listOf(
                SharedJobCard(id = "1", jobNumber = "JC-1001", customerName = "Test Customer", bikeModel = "Honda CBR", bikeReg = "ABC 123 GP", status = "OPEN"),
                SharedJobCard(id = "2", jobNumber = "JC-1002", customerName = "Jane Rider", bikeModel = "Yamaha MT-07", bikeReg = "XYZ 789 GP", status = "IN_PROGRESS"),
                SharedJobCard(id = "3", jobNumber = "JC-1003", customerName = "Pieter Botha", bikeModel = "KTM 390 Duke", bikeReg = "DEF 456 GP", status = "OPEN"),
            ))
        }
    }

    MaterialTheme {
        if (selected == null) {
            Column {
                Button(onClick = {
                    scope.launch {
                        val n = dao.count("germiston_main") + 1001
                        val now = Clock.System.now().toEpochMilliseconds()
                        dao.insert(
                            SharedJobCard(
                                id = now.toString(),
                                jobNumber = "JC-$n",
                                customerName = "New Customer $n",
                                bikeModel = "Unknown Bike",
                                status = "OPEN",
                                createdAt = now
                            )
                        )
                    }
                }) { Text("+ New Job") }

                JobCardListScreen(jobs = jobs, onJobClick = { selected = it })
            }
        } else {
            Column {
                Button(onClick = { selected = null }) { Text("< Back") }
                JobCardScreen(selected!!)
            }
        }
    }
}
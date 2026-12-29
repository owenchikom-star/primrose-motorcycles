package com.owen.shared

import androidx.compose.runtime.*
import androidx.compose.ui.window.ComposeUIViewController
import com.owen.shared.databaseBuilder.getDatabaseBuilder
import com.owen.shared.model.SharedJobCard
import com.owen.shared.model.getRoomDatabase
import com.owen.shared.ui.JobCardListScreen
import com.owen.shared.ui.JobCardScreen
import kotlinx.coroutines.launch

@Suppress("unused")
fun mainViewController() = ComposeUIViewController {
    val dao = remember { getRoomDatabase(getDatabaseBuilder()).jobCardDao() }
    val jobs by dao.getAll("germiston_main").collectAsState(initial = emptyList())
    var selected by remember { mutableStateOf<SharedJobCard?>(null) }

    LaunchedEffect(Unit) {
        if (dao.count("germiston_main") == 0) {
            dao.insertAll(listOf(
                SharedJobCard(id = "1", jobNumber = "JC-1001", customerName = "Test Customer", bikeModel = "Honda CBR", bikeReg = "ABC 123 GP", status = "OPEN"),
                SharedJobCard(id = "2", jobNumber = "JC-1002", customerName = "Jane Rider", bikeModel = "Yamaha MT-07", bikeReg = "XYZ 789 GP", status = "IN_PROGRESS"),
                SharedJobCard(id = "3", jobNumber = "JC-1003", customerName = "Pieter Botha", bikeModel = "KTM 390 Duke", bikeReg = "DEF 456 GP", status = "OPEN"),
            ))
        }
    }

    if (selected == null) {
        JobCardListScreen(jobs = jobs, onJobClick = { selected = it })
    } else {
        JobCardScreen(selected!!)
    }
}
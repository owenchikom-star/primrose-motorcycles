package com.owen.shared

import androidx.compose.ui.window.ComposeUIViewController
import com.owen.shared.model.SharedJobCard
import com.owen.shared.ui.JobCardScreen

@Suppress("unused")
fun MainViewController() = ComposeUIViewController {
    val job = SharedJobCard(
        id = "1",
        jobNumber = "JC-1001",
        customerName = "Test Customer",
        bikeModel = "Honda CBR",
        bikeReg = "ABC 123 GP",
        status = "OPEN",
    )
    JobCardScreen(job)
}

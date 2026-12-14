package com.owen.shared.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.owen.shared.model.SharedJobCard
import kotlin.math.abs
import kotlin.math.round

@Composable
fun JobCardScreen(job: SharedJobCard) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = "Primrose Motorcycles",
            style = MaterialTheme.typography.headlineMedium
        )
        Text(
            text = "Job: ${job.jobNumber}  •  ${job.status}",
            style = MaterialTheme.typography.titleMedium
        )

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(text = "Customer", style = MaterialTheme.typography.titleSmall)
                Text(text = "Name: ${job.customerName.ifBlank { "-" }}")
                Text(text = "Phone: ${job.customerPhone.ifBlank { "-" }}")
                Text(text = "Address: ${job.customerAddress.ifBlank { "-" }}")
                Text(text = "Payment: ${job.paymentType}  •  Order: ${job.orderNo.ifBlank { "-" }}")
            }
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(text = "Bike", style = MaterialTheme.typography.titleSmall)
                Text(text = "Model: ${job.bikeModel.ifBlank { "-" }}  •  Color: ${job.bikeColor.ifBlank { "-" }}")
                Text(text = "Reg: ${job.bikeReg.ifBlank { "-" }}  •  Mileage: ${job.mileage.ifBlank { "-" }}")
                Text(text = "VIN: ${job.vinNo.ifBlank { "-" }}  •  Eng: ${job.engNo.ifBlank { "-" }}")
            }
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(text = "Checklist Totals", style = MaterialTheme.typography.titleSmall)
                Text(text = "Engine Oil: ${job.engineOilQty}  R${job.engineOilR} / C${job.engineOilC}")
                Text(text = "Gearbox: ${job.gearBoxQty}  R${job.gearBoxR} / C${job.gearBoxC}")
                Text(text = "Brake Fluid: ${job.brakeFluidQty}  R${job.brakeFluidR} / C${job.brakeFluidC}")
                Text(text = "Service Fee: R${job.serviceFeeR} / C${job.serviceFeeC}")
                Text(text = "Spares: R${job.sparesR} / C${job.sparesC}")
                HorizontalDivider()
                Text(
                    text = "Total R: R${job.calculateTotalR().formatTwoDecimals()}",
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "Total C: C${job.calculateTotalC().formatTwoDecimals()}",
                    style = MaterialTheme.typography.titleMedium
                )
                Text(text = "Next Service: ${job.nextServiceKms} km")
            }
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(text = "Notes", style = MaterialTheme.typography.titleSmall)
                Text(text = "Customer: ${job.customerInstructions.ifBlank { "-" }}")
                Text(text = "Workshop: ${job.workshopNotes.ifBlank { "-" }}")
                Text(text = "Repairs: ${job.workshopRepairs.ifBlank { "-" }}")
                Text(text = "Spares List: ${job.sparesList.ifBlank { "-" }}")
                Text(text = "Technician: ${job.technician.ifBlank { "-" }}")
            }
        }
    }
}

private fun Double.formatTwoDecimals(): String {
    val cents = round(this * 100).toLong()
    val wholePart = cents / 100
    val decimalPart = abs(cents % 100)
    return "$wholePart.${if (decimalPart < 10) "0$decimalPart" else decimalPart}"
}

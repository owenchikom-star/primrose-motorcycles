package com.owen.shared.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

enum class JobStatus { OPEN, IN_PROGRESS, WAITING_PARTS, DONE, COLLECTED }
@Entity(tableName = "job_cards")
data class SharedJobCard @OptIn(ExperimentalTime::class) constructor(
    @PrimaryKey val id: String = "",
    val jobNumber: String = "",
    val branchId: String = "germiston_main",
    val orderNo: String = "",
    val paymentType: String = "CASH",
    val customerName: String = "",
    val customerAddress: String = "",
    val customerPhone: String = "",
    val bikeModel: String = "",
    val bikeColor: String = "",
    val bikeReg: String = "",
    val mileage: String = "",
    val vinNo: String = "",
    val engNo: String = "",
    val customerInstructions: String = "",
    val workshopNotes: String = "",
    val workshopRepairs: String = "",
    val sparesList: String = "",
    val finalTotal: String = "",
    // Checklist
    val engineOilQty: String = "",
    val engineOilR: String = "",
    val engineOilC: String = "",
    val gearBoxQty: String = "",
    val gearBoxR: String = "",
    val gearBoxC: String = "",
    val brakeFluidQty: String = "",
    val brakeFluidR: String = "",
    val brakeFluidC: String = "",
    val airFilterR: String = "",
    val airFilterC: String = "",
    val oilFilterR: String = "",
    val oilFilterC: String = "",
    val engineCleanedR: String = "",
    val engineCleanedC: String = "",
    val washedR: String = "",
    val washedC: String = "",
    val serviceFeeR: String = "",
    val serviceFeeC: String = "",
    val driver: String = "",
    val driverPhone: String = "",
    val sparesR: String = "",
    val sparesC: String = "",
    val finalTotalR: String = "",
    val finalTotalC: String = "",
    val nextServiceKms: String = "",
    val status: String = "OPEN",
    val reportedIssue: String = "",
    val createdAt: Long = Clock.System.now().toEpochMilliseconds(),
    val checklistDone: Boolean = false,
    val quotationDone: Boolean = false,
    val customerSignature: String = "",
    val technician: String = "",
    val isSynced: Boolean = false
) {
    fun getStatusEnum(): JobStatus = runCatching { JobStatus.valueOf(status) }.getOrDefault(JobStatus.OPEN)

    // Shared logic - same on Android + iOS
    fun calculateTotalR(): Double {
        val values = listOf(
            engineOilR,
            gearBoxR,
            brakeFluidR,
            airFilterR,
            oilFilterR,
            engineCleanedR,
            washedR,
            serviceFeeR,
            sparesR,
        )
        return values.sumOf { it.toDoubleOrNull() ?: 0.0 }
    }

    fun calculateTotalC(): Double {
        val values = listOf(
            engineOilC,
            gearBoxC,
            brakeFluidC,
            airFilterC,
            oilFilterC,
            engineCleanedC,
            washedC,
            serviceFeeC,
            sparesC,
        )
        return values.sumOf { it.toDoubleOrNull() ?: 0.0 }
    }
}

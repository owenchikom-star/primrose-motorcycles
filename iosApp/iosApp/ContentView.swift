import SwiftUI
import sharedKit

struct ContentView: View {
    let job = SharedJobCard(
        id: "1",
        jobNumber: "JC-12345",
        customerName: "Test Customer",
        bikeModel: "Honda CBR",
        bikeReg: "ABC 123 GP",
        status: "OPEN",
        orderNo: "",
        paymentType: "CASH",
        customerAddress: "",
        customerPhone: "",
        bikeColor: "",
        mileage: "",
        vinNo: "",
        engNo: "",
        customerInstructions: "",
        workshopNotes: "",
        workshopRepairs: "",
        sparesList: "",
        finalTotal: "",
        engineOilQty: "",
        engineOilR: "",
        engineOilC: "",
        gearBoxQty: "",
        gearBoxR: "",
        gearBoxC: "",
        brakeFluidQty: "",
        brakeFluidR: "",
        brakeFluidC: "",
        airFilterR: "",
        airFilterC: "",
        oilFilterR: "",
        oilFilterC: "",
        engineCleanedR: "",
        engineCleanedC: "",
        washedR: "",
        washedC: "",
        serviceFeeR: "",
        serviceFeeC: "",
        driver: "",
        driverPhone: "",
        sparesR: "",
        sparesC: "",
        finalTotalR: "",
        finalTotalC: "",
        nextServiceKms: "",
        reportedIssue: "",
        createdAt: 0,
        checklistDone: false,
        quotationDone: false,
        customerSignature: "",
        technician: ""
    )

    var body: some View {
        VStack(alignment: .leading, spacing: 12) {
            Text("Primrose Motorcycles")
                .font(.largeTitle).bold()
            Text("Job: \(job.jobNumber)")
            Text("Customer: \(job.customerName)")
            Text("Bike: \(job.bikeModel) - \(job.bikeReg)")
            Text("Status: \(job.status)")
            Text("Total R: R\(job.calculateTotalR(), specifier: "%.2f")")
            Spacer()
        }
        .padding()
    }
}

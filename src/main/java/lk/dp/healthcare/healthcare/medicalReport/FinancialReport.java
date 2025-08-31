package lk.dp.healthcare.healthcare.medicalReport;

import lk.dp.healthcare.healthcare.model.Patient;

public class FinancialReport implements ReportVisitor {
    @Override
    public void visit(Patient patient) {
        System.out.println("Financial Report:");
        System.out.println("Patient: " + patient.getFullName());
        System.out.println("Outstanding Balance: $200");
    }
}

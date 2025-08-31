package lk.dp.healthcare.healthcare.medicalReport;

import lk.dp.healthcare.healthcare.model.Patient;

public class TreatmentSummaryReport implements ReportVisitor {
    @Override
    public void visit(Patient patient) {
        System.out.println("Treatment Summary Report:");
        System.out.println("Patient: " + patient.getFullName());
        System.out.println("Diagnosis: " + patient.getDiagnosis());
    }
}


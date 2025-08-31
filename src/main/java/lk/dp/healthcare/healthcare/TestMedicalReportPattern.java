package lk.dp.healthcare.healthcare;

import lk.dp.healthcare.healthcare.medicalReport.FinancialReport;

import lk.dp.healthcare.healthcare.medicalReport.ReportVisitor;
import lk.dp.healthcare.healthcare.medicalReport.TreatmentSummaryReport;
import lk.dp.healthcare.healthcare.model.Patient;

public class TestMedicalReportPattern {
    public static void main(String[] args) {
        Patient p1 = new Patient("John Doe", "Flu");

        ReportVisitor treatmentReport = new TreatmentSummaryReport();
        ReportVisitor financialReport = new FinancialReport();

        // Generate reports without changing Patient class
        p1.accept(treatmentReport);
        p1.accept(financialReport);
    }
}

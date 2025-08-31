package lk.dp.healthcare.healthcare.medicalReport;

public interface MedicalData {
    void accept(ReportVisitor visitor);
}


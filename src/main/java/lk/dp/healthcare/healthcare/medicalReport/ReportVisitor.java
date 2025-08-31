package lk.dp.healthcare.healthcare.medicalReport;

import lk.dp.healthcare.healthcare.model.Patient;

public interface ReportVisitor {
    void visit(Patient patient);

}


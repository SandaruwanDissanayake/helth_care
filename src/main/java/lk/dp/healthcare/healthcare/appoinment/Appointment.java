package lk.dp.healthcare.healthcare.appoinment;

import lk.dp.healthcare.healthcare.model.Doctor;
import lk.dp.healthcare.healthcare.model.Patient;

public class Appointment {
    private Patient patient;
    private Doctor doctor;
    private String dateTime;

    public Appointment(Patient patient, Doctor doctor, String dateTime) {
        this.patient = patient;
        this.doctor = doctor;
        this.dateTime = dateTime;
    }

    public Patient getPatient() {
        return patient;
    }
    public Doctor getDoctor() {
        return doctor;
    }
    public String getDateTime() {
        return dateTime;
    }

    @Override
    public String toString() {

        return patient.getFullName() + " with Dr. " + doctor.getFullName() + " at " + dateTime;
    }
}


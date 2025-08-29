package lk.dp.healthcare.healthcare.appoinment;


import lk.dp.healthcare.healthcare.model.Doctor;
import lk.dp.healthcare.healthcare.model.Patient;

import java.time.LocalDate;
import java.time.LocalTime;

public class AppointmentController {
    private SchedulerMediator mediator;

    public AppointmentController(SchedulerMediator mediator) {
        this.mediator = mediator;
    }

    public void createAppointment(String patientName, String doctorName, LocalDate date, LocalTime time) {
        Patient patient = new Patient(patientName);
        Doctor doctor = new Doctor(doctorName);

        boolean success = mediator.bookAppointment(patientName, doctorName, date,time);
        if (success) {
            System.out.println("✅ Appointment successfully created in controller.");
        } else {
            System.out.println("❌ Failed to create appointment in controller.");
        }
    }
}


package lk.dp.healthcare.healthcare.appoinment;

import lk.dp.healthcare.healthcare.model.Appointment;
import lk.dp.healthcare.healthcare.model.Doctor;
import lk.dp.healthcare.healthcare.model.Patient;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface SchedulerMediator {
    boolean bookAppointment(String patient, String doctor, LocalDate date, LocalTime time);
    boolean cancelAppointment(Appointment appointment);
    void saveAppointments();
    List<Appointment> getAppointmentsByDoctor(String doctorEmail);
    List<Appointment> getAppointmentsByPatient(String patientEmail);
}
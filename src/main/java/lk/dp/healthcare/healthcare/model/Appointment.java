package lk.dp.healthcare.healthcare.model;

import javafx.beans.property.*;
import java.time.LocalDate;
import java.time.LocalTime;

public class Appointment {
    private final StringProperty appointmentId;
    private final StringProperty patientEmail;
    private final StringProperty doctorEmail;
    private final ObjectProperty<LocalDate> appointmentDate;
    private final ObjectProperty<LocalTime> appointmentTime;
    private final StringProperty appointmentType;
    private final StringProperty reason;
    private final StringProperty status;

    public Appointment() {
        this.appointmentId = new SimpleStringProperty();
        this.patientEmail = new SimpleStringProperty();
        this.doctorEmail = new SimpleStringProperty();
        this.appointmentDate = new SimpleObjectProperty<>();
        this.appointmentTime = new SimpleObjectProperty<>();
        this.appointmentType = new SimpleStringProperty();
        this.reason = new SimpleStringProperty();
        this.status = new SimpleStringProperty();
    }




    public StringProperty appointmentIdProperty() {
        return appointmentId;
    }
    public StringProperty patientNameProperty() {
        return patientEmail;
    }
    public StringProperty doctorNameProperty() {
        return doctorEmail;
    }
    public ObjectProperty<LocalDate> appointmentDateProperty() {
        return appointmentDate;
    }
    public ObjectProperty<LocalTime> appointmentTimeProperty() {
        return appointmentTime;
    }
    public StringProperty appointmentTypeProperty() {
        return appointmentType;
    }
    public StringProperty reasonProperty() {
        return reason;
    }
    public StringProperty statusProperty() {
        return status;
    }


    public String getAppointmentId() {
        return appointmentId.get();
    }
    public void setAppointmentId(String appointmentId) {
        this.appointmentId.set(appointmentId);
    }

    public String getPatientEmail() {
        return patientEmail.get();
    }
    public void setPatientEmail(String patientName) {
        this.patientEmail.set(patientName);
    }

    public String getDoctorEmail() {
        return doctorEmail.get();
    }
    public void setDoctorEmail(String doctorName) {
        this.doctorEmail.set(doctorName);
    }

    public LocalDate getAppointmentDate() {
        return appointmentDate.get();
    }
    public void setAppointmentDate(LocalDate appointmentDate) {
        this.appointmentDate.set(appointmentDate);
    }

    public LocalTime getAppointmentTime() {
        return appointmentTime.get();
    }
    public void setAppointmentTime(LocalTime appointmentTime) {
        this.appointmentTime.set(appointmentTime);
    }

    public String getAppointmentType() {
        return appointmentType.get();
    }
    public void setAppointmentType(String appointmentType) {
        this.appointmentType.set(appointmentType);
    }

    public String getReason() {
        return reason.get();
    }
    public void setReason(String reason) {
        this.reason.set(reason);
    }

    public String getStatus() {
        return status.get();
    }
    public void setStatus(String status) {
        this.status.set(status);
    }
}

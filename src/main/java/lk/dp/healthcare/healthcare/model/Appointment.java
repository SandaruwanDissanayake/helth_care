package lk.dp.healthcare.healthcare.model;

import javafx.beans.property.*;
import java.time.LocalDate;
import java.time.LocalTime;

public class Appointment {
    private final StringProperty appointmentId;
    private final StringProperty patientName;
    private final StringProperty doctorName;
    private final ObjectProperty<LocalDate> appointmentDate;
    private final ObjectProperty<LocalTime> appointmentTime;
    private final StringProperty appointmentType;
    private final StringProperty reason;
    private final StringProperty status;

    public Appointment() {
        this.appointmentId = new SimpleStringProperty();
        this.patientName = new SimpleStringProperty();
        this.doctorName = new SimpleStringProperty();
        this.appointmentDate = new SimpleObjectProperty<>();
        this.appointmentTime = new SimpleObjectProperty<>();
        this.appointmentType = new SimpleStringProperty();
        this.reason = new SimpleStringProperty();
        this.status = new SimpleStringProperty();
    }

    // Property getters
    public StringProperty appointmentIdProperty() { return appointmentId; }
    public StringProperty patientNameProperty() { return patientName; }
    public StringProperty doctorNameProperty() { return doctorName; }
    public ObjectProperty<LocalDate> appointmentDateProperty() { return appointmentDate; }
    public ObjectProperty<LocalTime> appointmentTimeProperty() { return appointmentTime; }
    public StringProperty appointmentTypeProperty() { return appointmentType; }
    public StringProperty reasonProperty() { return reason; }
    public StringProperty statusProperty() { return status; }

    // Standard getters and setters
    public String getAppointmentId() { return appointmentId.get(); }
    public void setAppointmentId(String appointmentId) { this.appointmentId.set(appointmentId); }

    public String getPatientName() { return patientName.get(); }
    public void setPatientName(String patientName) { this.patientName.set(patientName); }

    public String getDoctorName() { return doctorName.get(); }
    public void setDoctorName(String doctorName) { this.doctorName.set(doctorName); }

    public LocalDate getAppointmentDate() { return appointmentDate.get(); }
    public void setAppointmentDate(LocalDate appointmentDate) { this.appointmentDate.set(appointmentDate); }

    public LocalTime getAppointmentTime() { return appointmentTime.get(); }
    public void setAppointmentTime(LocalTime appointmentTime) { this.appointmentTime.set(appointmentTime); }

    public String getAppointmentType() { return appointmentType.get(); }
    public void setAppointmentType(String appointmentType) { this.appointmentType.set(appointmentType); }

    public String getReason() { return reason.get(); }
    public void setReason(String reason) { this.reason.set(reason); }

    public String getStatus() { return status.get(); }
    public void setStatus(String status) { this.status.set(status); }
}

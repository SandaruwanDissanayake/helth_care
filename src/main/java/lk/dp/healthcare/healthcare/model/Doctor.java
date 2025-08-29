package lk.dp.healthcare.healthcare.model;

import javafx.beans.property.*;

public class Doctor {
    private final StringProperty doctorId;
    private final StringProperty fullName;
    private final StringProperty specialization;
    private final StringProperty contact;
    private final StringProperty email;
    private final StringProperty qualifications;
    private final IntegerProperty experience;
    private final StringProperty availability;
    private final DoubleProperty consultationFee;
    private final StringProperty status;

    public Doctor() {
        this.doctorId = new SimpleStringProperty();
        this.fullName = new SimpleStringProperty();
        this.specialization = new SimpleStringProperty();
        this.contact = new SimpleStringProperty();
        this.email = new SimpleStringProperty();
        this.qualifications = new SimpleStringProperty();
        this.experience = new SimpleIntegerProperty();
        this.availability = new SimpleStringProperty();
        this.consultationFee = new SimpleDoubleProperty();
        this.status = new SimpleStringProperty();
    }

    public Doctor (String fullname){
        this();
        this.fullName.set(fullname);
    }

    public Doctor(String doctorId, String fullName, String specialization, String contact,
                  String email, String qualifications, int experience,
                  String availability, double consultationFee, String status) {
        this.doctorId = new SimpleStringProperty(doctorId);
        this.fullName = new SimpleStringProperty(fullName);
        this.specialization = new SimpleStringProperty(specialization);
        this.contact = new SimpleStringProperty(contact);
        this.email = new SimpleStringProperty(email);
        this.qualifications = new SimpleStringProperty(qualifications);
        this.experience = new SimpleIntegerProperty(experience);
        this.availability = new SimpleStringProperty(availability);
        this.consultationFee = new SimpleDoubleProperty(consultationFee);
        this.status = new SimpleStringProperty(status);
    }




    // Property getters and standard getters/setters for all fields
    public StringProperty doctorIdProperty() { return doctorId; }
    public String getDoctorId() { return doctorId.get(); }
    public void setDoctorId(String doctorId) { this.doctorId.set(doctorId); }

    public StringProperty fullNameProperty() { return fullName; }
    public String getFullName() { return fullName.get(); }
    public void setFullName(String fullName) { this.fullName.set(fullName); }

    public StringProperty specializationProperty() { return specialization; }
    public String getSpecialization() { return specialization.get(); }
    public void setSpecialization(String specialization) { this.specialization.set(specialization); }

    public StringProperty contactProperty() { return contact; }
    public String getContact() { return contact.get(); }
    public void setContact(String contact) { this.contact.set(contact); }

    public StringProperty emailProperty() { return email; }
    public String getEmail() { return email.get(); }
    public void setEmail(String email) { this.email.set(email); }

    public StringProperty qualificationsProperty() { return qualifications; }
    public String getQualifications() { return qualifications.get(); }
    public void setQualifications(String qualifications) { this.qualifications.set(qualifications); }

    public IntegerProperty experienceProperty() { return experience; }
    public int getExperience() { return experience.get(); }
    public void setExperience(int experience) { this.experience.set(experience); }

    public StringProperty availabilityProperty() { return availability; }
    public String getAvailability() { return availability.get(); }
    public void setAvailability(String availability) { this.availability.set(availability); }

    public DoubleProperty consultationFeeProperty() { return consultationFee; }
    public double getConsultationFee() { return consultationFee.get(); }
    public void setConsultationFee(double consultationFee) { this.consultationFee.set(consultationFee); }

    public StringProperty statusProperty() { return status; }
    public String getStatus() { return status.get(); }
    public void setStatus(String status) { this.status.set(status); }
}
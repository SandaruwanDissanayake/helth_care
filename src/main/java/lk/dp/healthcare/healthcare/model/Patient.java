package lk.dp.healthcare.healthcare.model;

import javafx.beans.property.*;

public class Patient {
    private final StringProperty patientId;
    private final StringProperty fullName;
    private final StringProperty nic;
    private final StringProperty phone;
    private final IntegerProperty age;
    private final StringProperty gender;
    private final StringProperty status;

    public Patient(String patientId, String fullName, String nic, String phone, int age, String gender, String status) {
        this.patientId = new SimpleStringProperty(patientId);
        this.fullName = new SimpleStringProperty(fullName);
        this.nic = new SimpleStringProperty(nic);
        this.phone = new SimpleStringProperty(phone);
        this.age = new SimpleIntegerProperty(age);
        this.gender = new SimpleStringProperty(gender);
        this.status = new SimpleStringProperty(status);
    }

    // Property getters
    public StringProperty patientIdProperty() { return patientId; }
    public StringProperty fullNameProperty() { return fullName; }
    public StringProperty nicProperty() { return nic; }
    public StringProperty phoneProperty() { return phone; }
    public IntegerProperty ageProperty() { return age; }
    public StringProperty genderProperty() { return gender; }
    public StringProperty statusProperty() { return status; }

    // Standard getters
    public String getPatientId() { return patientId.get(); }
    public String getFullName() { return fullName.get(); }
    public String getNic() { return nic.get(); }
    public String getPhone() { return phone.get(); }
    public int getAge() { return age.get(); }
    public String getGender() { return gender.get(); }
    public String getStatus() { return status.get(); }

    // Setters
    public void setPatientId(String patientId) { this.patientId.set(patientId); }
    public void setFullName(String fullName) { this.fullName.set(fullName); }
    public void setNic(String nic) { this.nic.set(nic); }
    public void setPhone(String phone) { this.phone.set(phone); }
    public void setAge(int age) { this.age.set(age); }
    public void setGender(String gender) { this.gender.set(gender); }
    public void setStatus(String status) { this.status.set(status); }
}

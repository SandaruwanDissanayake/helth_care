package lk.dp.healthcare.healthcare.model;

import javafx.beans.property.*;
import java.time.LocalDate;

public class Patient {
    private final StringProperty patientId;
    private final StringProperty fullName;
    private final StringProperty nic;
    private final ObjectProperty<LocalDate> dob;
    private final IntegerProperty age;
    private final StringProperty gender;
    private final StringProperty phone;
    private final StringProperty email;
    private final StringProperty address;
    private final StringProperty emergencyContactName;
    private final StringProperty emergencyContactPhone;
    private final StringProperty emergencyRelationship;
    private final StringProperty bloodGroup;
    private final StringProperty allergies;
    private final StringProperty medicalHistory;
    private final StringProperty status;


    public Patient() {
        this.patientId = new SimpleStringProperty();
        this.fullName = new SimpleStringProperty();
        this.nic = new SimpleStringProperty();
        this.dob = new SimpleObjectProperty<>();
        this.age = new SimpleIntegerProperty();
        this.gender = new SimpleStringProperty();
        this.phone = new SimpleStringProperty();
        this.email = new SimpleStringProperty();
        this.address = new SimpleStringProperty();
        this.emergencyContactName = new SimpleStringProperty();
        this.emergencyContactPhone = new SimpleStringProperty();
        this.emergencyRelationship = new SimpleStringProperty();
        this.bloodGroup = new SimpleStringProperty();
        this.allergies = new SimpleStringProperty();
        this.medicalHistory = new SimpleStringProperty();
        this.status = new SimpleStringProperty();
    }

    public Patient(String fullname){
        this();
        this.fullName.setValue(fullname);
    }

    public Patient(String patientId, String fullName, String nic, LocalDate dob, int age,
                   String gender, String phone, String email, String address,
                   String emergencyContactName, String emergencyContactPhone,
                   String emergencyRelationship, String bloodGroup, String allergies,
                   String medicalHistory, String status) {

        this.patientId = new SimpleStringProperty(patientId);
        this.fullName = new SimpleStringProperty(fullName);
        this.nic = new SimpleStringProperty(nic);
        this.dob = new SimpleObjectProperty<>(dob);
        this.age = new SimpleIntegerProperty(age);
        this.gender = new SimpleStringProperty(gender);
        this.phone = new SimpleStringProperty(phone);
        this.email = new SimpleStringProperty(email);
        this.address = new SimpleStringProperty(address);
        this.emergencyContactName = new SimpleStringProperty(emergencyContactName);
        this.emergencyContactPhone = new SimpleStringProperty(emergencyContactPhone);
        this.emergencyRelationship = new SimpleStringProperty(emergencyRelationship);
        this.bloodGroup = new SimpleStringProperty(bloodGroup);
        this.allergies = new SimpleStringProperty(allergies);
        this.medicalHistory = new SimpleStringProperty(medicalHistory);
        this.status = new SimpleStringProperty(status);
    }


    // Property getters and standard getters/setters for all fields
    public StringProperty patientIdProperty() { return patientId; }
    public String getPatientId() { return patientId.get(); }
    public void setPatientId(String patientId) { this.patientId.set(patientId); }

    public StringProperty fullNameProperty() { return fullName; }
    public String getFullName() { return fullName.get(); }
    public void setFullName(String fullName) { this.fullName.set(fullName); }

    public StringProperty nicProperty() { return nic; }
    public String getNic() { return nic.get(); }
    public void setNic(String nic) { this.nic.set(nic); }

    public ObjectProperty<LocalDate> dobProperty() { return dob; }
    public LocalDate getDob() { return dob.get(); }
    public void setDob(LocalDate dob) { this.dob.set(dob); }

    public IntegerProperty ageProperty() { return age; }
    public int getAge() { return age.get(); }
    public void setAge(int age) { this.age.set(age); }

    public StringProperty genderProperty() { return gender; }
    public String getGender() { return gender.get(); }
    public void setGender(String gender) { this.gender.set(gender); }

    public StringProperty phoneProperty() { return phone; }
    public String getPhone() { return phone.get(); }
    public void setPhone(String phone) { this.phone.set(phone); }

    public StringProperty emailProperty() { return email; }
    public String getEmail() { return email.get(); }
    public void setEmail(String email) { this.email.set(email); }

    public StringProperty addressProperty() { return address; }
    public String getAddress() { return address.get(); }
    public void setAddress(String address) { this.address.set(address); }

    public StringProperty emergencyContactNameProperty() { return emergencyContactName; }
    public String getEmergencyContactName() { return emergencyContactName.get(); }
    public void setEmergencyContactName(String emergencyContactName) { this.emergencyContactName.set(emergencyContactName); }

    public StringProperty emergencyContactPhoneProperty() { return emergencyContactPhone; }
    public String getEmergencyContactPhone() { return emergencyContactPhone.get(); }
    public void setEmergencyContactPhone(String emergencyContactPhone) { this.emergencyContactPhone.set(emergencyContactPhone); }

    public StringProperty emergencyRelationshipProperty() { return emergencyRelationship; }
    public String getEmergencyRelationship() { return emergencyRelationship.get(); }
    public void setEmergencyRelationship(String emergencyRelationship) { this.emergencyRelationship.set(emergencyRelationship); }

    public StringProperty bloodGroupProperty() { return bloodGroup; }
    public String getBloodGroup() { return bloodGroup.get(); }
    public void setBloodGroup(String bloodGroup) { this.bloodGroup.set(bloodGroup); }

    public StringProperty allergiesProperty() { return allergies; }
    public String getAllergies() { return allergies.get(); }
    public void setAllergies(String allergies) { this.allergies.set(allergies); }

    public StringProperty medicalHistoryProperty() { return medicalHistory; }
    public String getMedicalHistory() { return medicalHistory.get(); }
    public void setMedicalHistory(String medicalHistory) { this.medicalHistory.set(medicalHistory); }

    public StringProperty statusProperty() { return status; }
    public String getStatus() { return status.get(); }
    public void setStatus(String status) { this.status.set(status); }
}
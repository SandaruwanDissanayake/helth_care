package lk.dp.healthcare.healthcare.model;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Doctor {
    private final StringProperty id;
    private final StringProperty name;
    private final StringProperty specialization;
    private final StringProperty contact;
    private final StringProperty availability;

    public Doctor(String id, String name, String specialization, String contact, String availability) {
        this.id = new SimpleStringProperty(id);
        this.name = new SimpleStringProperty(name);
        this.specialization = new SimpleStringProperty(specialization);
        this.contact = new SimpleStringProperty(contact);
        this.availability = new SimpleStringProperty(availability);
    }

    // Getters for properties
    public StringProperty idProperty() { return id; }
    public StringProperty nameProperty() { return name; }
    public StringProperty specializationProperty() { return specialization; }
    public StringProperty contactProperty() { return contact; }
    public StringProperty availabilityProperty() { return availability; }

    // Standard getters
    public String getId() { return id.get(); }
    public String getName() { return name.get(); }
    public String getSpecialization() { return specialization.get(); }
    public String getContact() { return contact.get(); }
    public String getAvailability() { return availability.get(); }

    // Setters
    public void setId(String id) { this.id.set(id); }
    public void setName(String name) { this.name.set(name); }
    public void setSpecialization(String specialization) { this.specialization.set(specialization); }
    public void setContact(String contact) { this.contact.set(contact); }
    public void setAvailability(String availability) { this.availability.set(availability); }
}
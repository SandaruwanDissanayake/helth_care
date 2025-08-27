package lk.dp.healthcare.healthcare.model;

import javafx.beans.property.*;
import java.time.LocalDate;

public class Payment {
    private final StringProperty paymentId;
    private final StringProperty patientName;
    private final StringProperty appointmentId;
    private final ObjectProperty<LocalDate> paymentDate;
    private final DoubleProperty amount;
    private final StringProperty paymentMethod;
    private final StringProperty status;
    private final StringProperty invoiceNumber;

    public Payment(String paymentId, String patientName, String appointmentId, LocalDate paymentDate,
                   double amount, String paymentMethod, String status, String invoiceNumber) {
        this.paymentId = new SimpleStringProperty(paymentId);
        this.patientName = new SimpleStringProperty(patientName);
        this.appointmentId = new SimpleStringProperty(appointmentId);
        this.paymentDate = new SimpleObjectProperty<>(paymentDate);
        this.amount = new SimpleDoubleProperty(amount);
        this.paymentMethod = new SimpleStringProperty(paymentMethod);
        this.status = new SimpleStringProperty(status);
        this.invoiceNumber = new SimpleStringProperty(invoiceNumber);
    }

    // Property getters
    public StringProperty paymentIdProperty() { return paymentId; }
    public StringProperty patientNameProperty() { return patientName; }
    public StringProperty appointmentIdProperty() { return appointmentId; }
    public ObjectProperty<LocalDate> paymentDateProperty() { return paymentDate; }
    public DoubleProperty amountProperty() { return amount; }
    public StringProperty paymentMethodProperty() { return paymentMethod; }
    public StringProperty statusProperty() { return status; }
    public StringProperty invoiceNumberProperty() { return invoiceNumber; }

    // Standard getters
    public String getPaymentId() { return paymentId.get(); }
    public String getPatientName() { return patientName.get(); }
    public String getAppointmentId() { return appointmentId.get(); }
    public LocalDate getPaymentDate() { return paymentDate.get(); }
    public double getAmount() { return amount.get(); }
    public String getPaymentMethod() { return paymentMethod.get(); }
    public String getStatus() { return status.get(); }
    public String getInvoiceNumber() { return invoiceNumber.get(); }

    // Setters
    public void setPaymentId(String paymentId) { this.paymentId.set(paymentId); }
    public void setPatientName(String patientName) { this.patientName.set(patientName); }
    public void setAppointmentId(String appointmentId) { this.appointmentId.set(appointmentId); }
    public void setPaymentDate(LocalDate paymentDate) { this.paymentDate.set(paymentDate); }
    public void setAmount(double amount) { this.amount.set(amount); }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod.set(paymentMethod); }
    public void setStatus(String status) { this.status.set(status); }
    public void setInvoiceNumber(String invoiceNumber) { this.invoiceNumber.set(invoiceNumber); }
}

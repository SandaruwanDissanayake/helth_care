package lk.dp.healthcare.healthcare.biling;

// Billing.java
public interface Billing {
    void processPayment(double amount, String patientName);
    String getBillingType();
}
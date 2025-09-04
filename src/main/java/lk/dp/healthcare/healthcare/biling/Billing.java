package lk.dp.healthcare.healthcare.biling;


public interface Billing {
    void processPayment(double amount, String patientName);
    String getBillingType();
}
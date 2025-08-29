package lk.dp.healthcare.healthcare.biling;

// BillingSystem.java
public abstract class BillingSystem {
    protected Billing billing;

    public BillingSystem(Billing billing) {
        this.billing = billing;
    }

    public abstract void generateBill(double amount, String patientName, String serviceType);
    public abstract String getBillDetails();
}
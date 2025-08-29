package lk.dp.healthcare.healthcare.biling;

// DirectBilling.java
public class DirectBilling implements Billing {
    @Override
    public void processPayment(double amount, String patientName) {
        System.out.println("Processing direct payment of $" + amount + " for " + patientName);
        // Actual payment processing logic would go here
    }

    @Override
    public String getBillingType() {
        return "Direct Payment";
    }
}


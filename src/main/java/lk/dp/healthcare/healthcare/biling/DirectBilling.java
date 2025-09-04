package lk.dp.healthcare.healthcare.biling;


public class DirectBilling implements Billing {
    @Override
    public void processPayment(double amount, String patientName) {
        System.out.println("Processing direct payment of $" + amount + " for " + patientName);

    }

    @Override
    public String getBillingType() {

        return "Direct Payment";
    }
}


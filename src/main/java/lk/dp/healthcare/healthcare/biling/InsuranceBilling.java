package lk.dp.healthcare.healthcare.biling;


public class InsuranceBilling implements Billing {
    private String insuranceProvider;
    private String policyNumber;

    public InsuranceBilling(String insuranceProvider, String policyNumber, double coverageAmount) {
        this.insuranceProvider = insuranceProvider;
        this.policyNumber = policyNumber;
    }

    @Override
    public void processPayment(double amount, String patientName) {



        System.out.println("Processing insurance claim with " + insuranceProvider +
                " (Policy: " + policyNumber + ") for " + patientName +
                ". Amount: $" + amount);

    }

    @Override
    public String getBillingType() {

        return "Insurance (" + insuranceProvider + ")";
    }


    public String getInsuranceProvider() {
        return insuranceProvider;
    }
    public String getPolicyNumber() {
        return policyNumber;
    }
}

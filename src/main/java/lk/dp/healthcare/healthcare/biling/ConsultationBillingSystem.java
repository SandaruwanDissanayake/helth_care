package lk.dp.healthcare.healthcare.biling;

// ConsultationBillingSystem.java
public class ConsultationBillingSystem extends BillingSystem {
    private String doctorName;
    private String consultationType;
    private String billDate;

    public ConsultationBillingSystem(Billing billing, String doctorName, String consultationType, String billDate) {
        super(billing);
        this.doctorName = doctorName;
        this.consultationType = consultationType;
        this.billDate = billDate;
    }

    @Override
    public void generateBill(double amount, String patientName, String serviceType) {
        System.out.println("Generating consultation bill:");
        System.out.println("Doctor: " + doctorName);
        System.out.println("Consultation Type: " + consultationType);
        System.out.println("Date: " + billDate);
        System.out.println("Patient: " + patientName);
        System.out.println("Service: " + serviceType);
        System.out.println("Amount: $" + amount);

        billing.processPayment(amount, patientName);
    }

    @Override
    public String getBillDetails() {
        return String.format("Consultation Bill - Doctor: %s, Type: %s, Date: %s, Payment: %s",
                doctorName, consultationType, billDate, billing.getBillingType());
    }

    // Getters
    public String getDoctorName() { return doctorName; }
    public String getConsultationType() { return consultationType; }
    public String getBillDate() { return billDate; }
}
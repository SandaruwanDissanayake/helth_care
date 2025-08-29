package lk.dp.healthcare.healthcare.dao;

import lk.dp.healthcare.healthcare.biling.ConsultationBillingSystem;
import lk.dp.healthcare.healthcare.database.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class BillingDAO {

    public void saveConsultationBill(ConsultationBillingSystem bill,
                                     double amount, String patientName, String serviceType) {
        String sql = "INSERT INTO payment (doctor, consultation_type, bill_date, " +
                "patient, service_type, amount) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, bill.getDoctorName());
            ps.setString(2, bill.getConsultationType());
            ps.setString(3, bill.getBillDate());
            ps.setString(4, patientName);
            ps.setString(5, serviceType);
            ps.setDouble(6, amount);


            ps.executeUpdate();
            System.out.println("✅ Bill saved successfully!");

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("❌ Failed to save bill: " + e.getMessage());
        }
    }
}

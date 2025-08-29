package lk.dp.healthcare.healthcare.appoinment;

import lk.dp.healthcare.healthcare.database.DatabaseConnection;
import lk.dp.healthcare.healthcare.model.Appointment;
import lk.dp.healthcare.healthcare.model.Doctor;
import lk.dp.healthcare.healthcare.model.Patient;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class ConcreteSchedulerMediator implements SchedulerMediator {

    private List<Appointment> appointments = new ArrayList<>();

    @Override
    public boolean bookAppointment(String patient, String doctor, LocalDate date, LocalTime time) {
        // Debug: Check if patient and doctor have valid emails


        if (patient == null || doctor == null) {
            System.out.println("⚠ Patient or Doctor object is null!");
            return false;
        }

        if (patient == null || doctor == null) {
            System.out.println("⚠ Patient or Doctor email is null!");
            return false;
        }

        // Check for time slot conflict
        if (isTimeSlotOccupied(doctor, date, time)) {
            System.out.println("⚠ Doctor already has an appointment at this time!");
            return false;
        }

        // Create and save appointment
        Appointment newAppointment = new Appointment();
        newAppointment.setPatientEmail(patient);
        newAppointment.setDoctorEmail(doctor);
        newAppointment.setAppointmentDate(date);
        newAppointment.setAppointmentTime(time);
        newAppointment.setStatus("Scheduled");

        System.out.println("New Appointment Details:");
        System.out.println("Doctor Email: " + newAppointment.getDoctorEmail());
        System.out.println("Patient Email: " + newAppointment.getPatientEmail());
        System.out.println("Date: " + newAppointment.getAppointmentDate());
        System.out.println("Time: " + newAppointment.getAppointmentTime());

        // Save to database
        if (saveAppointmentToDatabase(doctor,patient,date,time)) {
            appointments.add(newAppointment);
            System.out.println("✅ Appointment booked for " + patient +
                    " with Dr. " + doctor + " at " + date + " " + time);
            return true;
        }

        return false;
    }

    private boolean isTimeSlotOccupied(String doctorEmail, LocalDate date, LocalTime time) {
        String sql = "SELECT COUNT(*) FROM appointment WHERE doctor = ? AND date = ? AND time = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, doctorEmail);
            ps.setString(2, date.toString());
            ps.setString(3, time.toString());

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }

        } catch (SQLException e) {
            System.out.println("Error checking time slot: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    private boolean saveAppointmentToDatabase(String doctor,String patient,LocalDate date,LocalTime time) {
        String sql = "INSERT INTO appointment (doctor, patients, date, time, status) VALUES (?, ?, ?, ?, ?)";

        System.out.println("Saving to DB - Doctor: " + doctor +
                ", Patient: " + patient);

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, doctor);
            ps.setString(2, patient);
            ps.setString(3, String.valueOf(date));
            ps.setString(4, String.valueOf(time));
            ps.setString(5, "Done");

            int rowsAffected = ps.executeUpdate();
            System.out.println("Rows affected: " + rowsAffected);
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("Error saving appointment to database: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean cancelAppointment(Appointment appointment) {
        if (appointment == null) {
            System.out.println("⚠ Appointment object is null!");
            return false;
        }

        String sql = "DELETE FROM appointment WHERE doctor = ? AND patients = ? AND date = ? AND time = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, appointment.getDoctorEmail());
            ps.setString(2, appointment.getPatientEmail());
            ps.setString(3, appointment.getAppointmentDate().toString());
            ps.setString(4, appointment.getAppointmentTime().toString());

            int rowsAffected = ps.executeUpdate();

            if (rowsAffected > 0) {
                appointments.remove(appointment);
                System.out.println("🗑 Appointment canceled for patient " + appointment.getPatientEmail());
                return true;
            } else {
                System.out.println("⚠ No appointment found to cancel");
            }

        } catch (SQLException e) {
            System.out.println("Error canceling appointment: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public void saveAppointments() {
        loadAppointmentsFromDatabase();
        System.out.println("📅 Scheduled Appointments:");
        for (Appointment appt : appointments) {
            System.out.println("- " + appt);
        }
    }

    private void loadAppointmentsFromDatabase() {
        appointments.clear();
        String sql = "SELECT * FROM appointment";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Appointment appointment = new Appointment();
                appointment.setDoctorEmail(rs.getString("doctor"));
                appointment.setPatientEmail(rs.getString("patients"));
                appointment.setAppointmentDate(LocalDate.parse(rs.getString("date")));
                appointment.setAppointmentTime(LocalTime.parse(rs.getString("time")));
                appointment.setStatus(rs.getString("status"));

                appointments.add(appointment);
            }

            System.out.println("Loaded " + appointments.size() + " appointments from database");

        } catch (SQLException e) {
            System.out.println("Error loading appointments: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    public List<Appointment> getAppointmentsByDoctor(String doctorEmail) {
        List<Appointment> doctorAppointments = new ArrayList<>();

        if (doctorEmail == null || doctorEmail.trim().isEmpty()) {
            System.out.println("⚠ Doctor email is null or empty!");
            return doctorAppointments;
        }

        String sql = "SELECT * FROM appointment WHERE doctor = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, doctorEmail);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Appointment appointment = new Appointment();
                appointment.setDoctorEmail(rs.getString("doctor"));
                appointment.setPatientEmail(rs.getString("patients"));
                appointment.setAppointmentDate(LocalDate.parse(rs.getString("date")));
                appointment.setAppointmentTime(LocalTime.parse(rs.getString("time")));
                appointment.setStatus(rs.getString("status"));

                doctorAppointments.add(appointment);
            }

            System.out.println("Found " + doctorAppointments.size() + " appointments for doctor: " + doctorEmail);

        } catch (SQLException e) {
            System.out.println("Error getting doctor appointments: " + e.getMessage());
            e.printStackTrace();
        }

        return doctorAppointments;
    }

    @Override
    public List<Appointment> getAppointmentsByPatient(String patientEmail) {
        List<Appointment> patientAppointments = new ArrayList<>();

        if (patientEmail == null || patientEmail.trim().isEmpty()) {
            System.out.println("⚠ Patient email is null or empty!");
            return patientAppointments;
        }

        String sql = "SELECT * FROM appointment WHERE patients = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, patientEmail);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Appointment appointment = new Appointment();
                appointment.setDoctorEmail(rs.getString("doctor"));
                appointment.setPatientEmail(rs.getString("patients"));
                appointment.setAppointmentDate(LocalDate.parse(rs.getString("date")));
                appointment.setAppointmentTime(LocalTime.parse(rs.getString("time")));
                appointment.setStatus(rs.getString("status"));

                patientAppointments.add(appointment);
            }

            System.out.println("Found " + patientAppointments.size() + " appointments for patient: " + patientEmail);

        } catch (SQLException e) {
            System.out.println("Error getting patient appointments: " + e.getMessage());
            e.printStackTrace();
        }

        return patientAppointments;
    }

    public List<Appointment> getAllAppointments() {
        loadAppointmentsFromDatabase();
        return new ArrayList<>(appointments);
    }

    public boolean updateAppointmentStatus(Appointment appointment, String newStatus) {
        if (appointment == null || newStatus == null) {
            System.out.println("⚠ Appointment or status is null!");
            return false;
        }

        String sql = "UPDATE appointment SET status = ? WHERE doctor = ? AND patients = ? AND date = ? AND time = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, newStatus);
            ps.setString(2, appointment.getDoctorEmail());
            ps.setString(3, appointment.getPatientEmail());
            ps.setString(4, appointment.getAppointmentDate().toString());
            ps.setString(5, appointment.getAppointmentTime().toString());

            int rowsAffected = ps.executeUpdate();

            if (rowsAffected > 0) {
                appointment.setStatus(newStatus);
                System.out.println("✅ Appointment status updated to: " + newStatus);
                return true;
            }

        } catch (SQLException e) {
            System.out.println("Error updating appointment status: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }
}
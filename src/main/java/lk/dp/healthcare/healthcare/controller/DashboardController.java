package lk.dp.healthcare.healthcare.controller;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.util.Duration;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DashboardController {

    // Header Components
    @FXML private Label lblDateTime;
    @FXML private Button btnLogout;

    // Navigation Menu - No direct references needed as we handle via onAction

    // Content Area
    @FXML private StackPane contentArea;
    @FXML private VBox dashboardView;

    // Dashboard View Components
    @FXML private Text txtTodayAppointments;
    @FXML private Text txtAvailableDoctors;
    @FXML private Text txtPendingPayments;
    @FXML private TableView<?> tblRecentAppointments;

    // Status Bar
    @FXML private Label lblStatus;

    // Initialize the dashboard when loaded
    @FXML
    public void initialize() {
        initializeDateTime();
        loadDashboardData();
        setupTableColumns();
    }

    // Set up automatic date/time updates
    private void initializeDateTime() {
        updateDateTime();
        Timeline timeline = new Timeline(
                new KeyFrame(Duration.seconds(60), e -> updateDateTime())
        );
        timeline.setCycleCount(Animation.INDEFINITE);
        timeline.play();
    }

    private void updateDateTime() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        lblDateTime.setText(LocalDateTime.now().format(formatter));
    }

    // Load sample data (replace with your actual data loading logic)
    private void loadDashboardData() {
        // In a real application, you would fetch this data from a service
        txtTodayAppointments.setText("25");
        txtAvailableDoctors.setText("12");
        txtPendingPayments.setText("5");

        // Sample status message
        lblStatus.setText("Dashboard data loaded successfully");
    }

    // Configure table columns (if needed)
    private void setupTableColumns() {
        // You can customize column behavior here if needed
    }

    // Navigation Methods
    @FXML
    private void showDashboard() {
        contentArea.getChildren().setAll(dashboardView);
        lblStatus.setText("Viewing Dashboard");
    }

    @FXML
    private void showAppointments() {
        loadView("/lk/dp/healthcare/healthcare/view/appointments.fxml", "Appointments");
    }

    @FXML
    private void showDoctors() {
        loadView("/lk/dp/healthcare/healthcare/view/doctors.fxml", "Doctors");
    }

    @FXML
    private void showPatients() {
        loadView("/lk/dp/healthcare/view/patients.fxml", "Patients");
    }

    @FXML
    private void showPayments() {
        loadView("/lk/dp/healthcare/view/payments.fxml", "Payments");
    }

    @FXML
    private void showReports() {
        loadView("/lk/dp/healthcare/view/reports.fxml", "Reports");
    }

    @FXML
    private void showSettings() {
        loadView("/lk/dp/healthcare/view/settings.fxml", "Settings");
    }

    // Helper method to load views
    private void loadView(String fxmlPath, String viewName) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent view = loader.load();  // Changed from StackPane to Parent
            contentArea.getChildren().setAll(view);
            lblStatus.setText("Viewing " + viewName);
        } catch (IOException e) {
            showError("Failed to load " + viewName + " view: " + e.getMessage());
        }
    }

    // Logout functionality
    @FXML
    private void handleLogout() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Logout Confirmation");
        alert.setHeaderText("Are you sure you want to logout?");
        alert.setContentText("Any unsaved changes will be lost.");

        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                // In a real application, you would navigate to the login screen
                lblStatus.setText("Logged out successfully");
                System.out.println("User logged out"); // Replace with actual logout logic
            }
        });
    }

    // Error handling
    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
        lblStatus.setText("Error: " + message);
    }
}
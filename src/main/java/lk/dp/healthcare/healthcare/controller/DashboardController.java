package lk.dp.healthcare.healthcare.controller;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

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

    private String currentUsername;
    private String currentUserRole;

    // Initialize the dashboard when loaded
    @FXML
    public void initialize() {
        initializeDateTime();
        loadDashboardData();
        setupTableColumns();
    }
    // Add this method to receive user data from LoginController
    public void initializeUserData(String username,String role) {
        this.currentUsername = username;
        this.currentUserRole = role;
        updateUIWithUserData();
    }

    private void updateUIWithUserData() {
//        if (lblWelcome != null) {
//            lblWelcome.setText("Welcome, " + currentUsername + "!");
//        }
//        if (lblUserInfo != null) {
//            lblUserInfo.setText("Logged in as: " + currentUsername);
//        }

        System.out.println("User data initialized: " + currentUsername);
        System.out.println("User role: " + currentUserRole);

        // You can customize the dashboard based on user role/permissions
        if ("admin".equals(currentUsername)) {
            // Enable admin features
            System.out.println("Admin privileges enabled");
        } else {
            // Disable or hide admin features
            System.out.println("Standard user privileges");
        }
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
        loadView("/lk/dp/healthcare/healthcare/view/patients.fxml", "Patients");
    }

    @FXML
    private void showPayments() {
        loadView("/lk/dp/healthcare/healthcare/view/payments.fxml", "Payments");
    }

    @FXML
    private void showReports() {
        loadView("/lk/dp/healthcare/healthcare/view/reports.fxml", "Reports");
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
            System.out.println(e);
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

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            performLogout();
        }
    }

    private void performLogout() {
        try {
            // Get the current stage from any scene component
            Stage currentStage = (Stage) lblStatus.getScene().getWindow();

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/lk/dp/healthcare/healthcare/view/login.fxml"));
            Parent root = loader.load();

            Scene scene = new Scene(root);
            currentStage.setScene(scene);
            currentStage.setTitle("Healthcare Login");
            currentStage.centerOnScreen();

            System.out.println("User '" + currentUsername + "' logged out successfully");

        } catch (IOException e) {
            showErrorAlert("Logout Error", "Failed to load login screen: " + e.getMessage());
            e.printStackTrace();
        }
    }
    private void showErrorAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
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

    public String getCurrentUserRole() {
        return currentUserRole;
    }

    public void setCurrentUserRole(String currentUserRole) {
        this.currentUserRole = currentUserRole;
    }
}
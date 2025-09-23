package lk.dp.healthcare.healthcare.controller;

import javafx.animation.*;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;
import lk.dp.healthcare.healthcare.security.*;

import java.awt.event.ActionEvent;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

public class DashboardController {


    @FXML private Label lblDateTime;
    @FXML private Button btnLogout;


    @FXML private Button navDashboard, navAppointments, navDoctors, navPatients, navPayments, navReports, navSettings;


    @FXML private StackPane contentArea;
    @FXML private VBox dashboardView;


    @FXML private Text txtTodayAppointments, txtAvailableDoctors, txtPendingPayments;
    @FXML private TableView<?> tblRecentAppointments;


    @FXML private Label lblStatus;

    @FXML
    public void initialize() {
        initializeDateTime();
        loadDashboardData();
        setupTableColumns();

        applyRbac();
    }


    public void initializeUserData(String username, String role) {
        Role r = Role.valueOf(role.toUpperCase());
        SessionContext.init(username, r);
        applyRbac();
        System.out.println("User: " + username + " | Role: " + r);
    }

    private void applyRbac() {
        if (navDashboard != null)   navDashboard.setDisable(!SessionContext.has(Permission.VIEW_DASHBOARD));
        if (navAppointments != null) navAppointments.setDisable(!SessionContext.has(Permission.VIEW_APPOINTMENTS));
        if (navDoctors != null)     navDoctors.setDisable(!SessionContext.has(Permission.VIEW_DOCTORS));
        if (navPatients != null)    navPatients.setDisable(!SessionContext.has(Permission.VIEW_PATIENTS));
        if (navPayments != null)    navPayments.setDisable(!SessionContext.has(Permission.VIEW_PAYMENTS));
        if (navReports != null)     navReports.setDisable(!SessionContext.has(Permission.VIEW_REPORTS));
        if (navSettings != null)    navSettings.setDisable(!SessionContext.has(Permission.VIEW_SETTINGS));
    }

    private boolean guard(Permission p) {
        if (!SessionContext.has(p)) {
            showError("You don't have permission to perform this action.");
            return false;
        }
        return true;
    }



    @FXML private void showDashboard() {
        if (!guard(Permission.VIEW_DASHBOARD)) return;
        contentArea.getChildren().setAll(dashboardView);
        lblStatus.setText("Viewing Dashboard");
    }

    @FXML private void showAppointments() {
        if (!guard(Permission.VIEW_APPOINTMENTS)) return;
        loadView("/lk/dp/healthcare/healthcare/view/appointments.fxml", "Appointments");
    }

    @FXML private void showDoctors() {
        if (!guard(Permission.VIEW_DOCTORS)) return;
        loadView("/lk/dp/healthcare/healthcare/view/doctors.fxml", "Doctors");
    }

    @FXML private void showPatients() {
        if (!guard(Permission.VIEW_PATIENTS)) return;
        loadView("/lk/dp/healthcare/healthcare/view/patients.fxml", "Patients");
    }

    @FXML private void showPayments() {
        if (!guard(Permission.VIEW_PAYMENTS)) return;
        loadView("/lk/dp/healthcare/healthcare/view/payments.fxml", "Payments");
    }

    @FXML private void showReports() {
        if (!guard(Permission.VIEW_REPORTS)) return;
        loadView("/lk/dp/healthcare/healthcare/view/reports.fxml", "Reports");
    }

    @FXML private void showSettings() {
        if (!guard(Permission.VIEW_SETTINGS)) return;
        loadView("/lk/dp/healthcare/view/settings.fxml", "Settings");
    }

    // ... keep the rest of your methods (loadView, logout, date/time, etc.)
    private void initializeDateTime() {
        updateDateTime();
        Timeline t = new Timeline(new KeyFrame(Duration.seconds(60), e -> updateDateTime()));
        t.setCycleCount(Animation.INDEFINITE);
        t.play();
    }

    private void updateDateTime() {
        lblDateTime.setText(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
    }

    private void loadDashboardData() {
        txtTodayAppointments.setText("25");
        txtAvailableDoctors.setText("12");
        txtPendingPayments.setText("5");
        lblStatus.setText("Dashboard data loaded successfully");
    }

    private void setupTableColumns() {}

    private void loadView(String fxmlPath, String viewName) {
        try {
            Parent view = new FXMLLoader(getClass().getResource(fxmlPath)).load();
            contentArea.getChildren().setAll(view);
            lblStatus.setText("Viewing " + viewName);
        } catch (IOException e) {
            showError("Failed to load " + viewName + " view: " + e.getMessage());
        }
    }

    private void showError(String msg) {
        new Alert(Alert.AlertType.ERROR, msg, ButtonType.OK).showAndWait();
        lblStatus.setText("Error: " + msg);
    }
    @FXML
    private void handleLogout() {
        try {
           Stage currentStage= (Stage) btnLogout.getScene().getWindow();
           FXMLLoader loader = new FXMLLoader(getClass().getResource("/lk/dp/healthcare/healthcare/view/login.fxml"));
           Parent root = loader.load();

           Scene scene = new Scene(root);
           currentStage.setScene(scene);
           currentStage.show();

            System.out.println("Logged out successfully");

        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Error loading login screen: " + e.getMessage());
        }
    }

}

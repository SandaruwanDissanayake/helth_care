package lk.dp.healthcare.healthcare.controller.dialog_box;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import lk.dp.healthcare.healthcare.medicalReport.FinancialReport;
import lk.dp.healthcare.healthcare.medicalReport.ReportVisitor;
import lk.dp.healthcare.healthcare.medicalReport.TreatmentSummaryReport;
import lk.dp.healthcare.healthcare.model.Patient;
import lk.dp.healthcare.healthcare.model.Appointment;


import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

public class MedicalReportDialogController {

    @FXML private TextField txtEmail;
    @FXML private TextField txtAppointmentNumber;
    @FXML private ToggleGroup tgReportType;
    @FXML private ToggleButton btnTreatmentReport;
    @FXML private ToggleButton btnFinancialReport;
    @FXML private TextArea txtReportOutput;

    private Stage dialogStage;
    private boolean generateClicked = false;
    private String generatedReport;


    @FXML
    public void initialize() {
        // Initialize services


        // Set default selection
        btnTreatmentReport.setSelected(true);

        // Add listener to auto-generate report when fields change
        //setupAutoGenerateListeners();
    }

    public void setDialogStage(Stage dialogStage) {
        this.dialogStage = dialogStage;
    }

    public boolean isGenerateClicked() {
        return generateClicked;
    }

    public String getGeneratedReport() {
        return generatedReport;
    }

    private void setupAutoGenerateListeners() {
        // Listen to email changes
        txtEmail.textProperty().addListener((observable, oldValue, newValue) -> {
            if (!newValue.trim().isEmpty()) {
                generateReport();
            }
        });

        // Listen to appointment number changes
        txtAppointmentNumber.textProperty().addListener((observable, oldValue, newValue) -> {
            if (!txtEmail.getText().trim().isEmpty()) {
                generateReport();
            }
        });

        // Listen to report type changes
        tgReportType.selectedToggleProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null && !txtEmail.getText().trim().isEmpty()) {
                generateReport();
            }
        });
    }

    private boolean validateInput() {
        String errorMessage = "";

        if (txtEmail.getText() == null || txtEmail.getText().trim().isEmpty()) {
            errorMessage += "Patient email is required!\n";
        } else if (!isValidEmail(txtEmail.getText().trim())) {
            errorMessage += "Please enter a valid email address!\n";
        }

        if (tgReportType.getSelectedToggle() == null) {
            errorMessage += "Please select a report type!\n";
        }

        if (errorMessage.isEmpty()) {
            return true;
        } else {
            showAlert("Validation Error", errorMessage);
            return false;
        }
    }

    private boolean isValidEmail(String email) {
        String emailRegex = "^[A-Za-z0-9+_.-]+@(.+)$";
        return email.matches(emailRegex);
    }

    @FXML
    private void handleGenerate() {
        if (validateInput()) {
            generateReport();
        }
    }

    private void generateReport() {
        if (!validateInput()) {
            return;
        }

        try {
            String email = txtEmail.getText().trim();
            String appointmentNumber = txtAppointmentNumber.getText().trim();
            String reportType = (String) tgReportType.getSelectedToggle().getUserData();

            System.out.println(email);
            System.out.println(appointmentNumber);
            System.out.println(reportType);

            Patient patient = new Patient(email, appointmentNumber);

            if ("TREATMENT".equals(reportType)) {
                if (!appointmentNumber.isEmpty()) {

                    ReportVisitor reportVisitor =new TreatmentSummaryReport();
                    patient.accept(reportVisitor);
                    System.out.println("Treatment");
                }
            } else {
                if (!appointmentNumber.isEmpty()) {

                    ReportVisitor financialReport =new FinancialReport();
                    patient.accept(financialReport);

                    System.out.println("Finantial");
                }
            }

            generateClicked = true;

        } catch (Exception e) {
            showAlert("Generation Error", "Error generating report: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void handleSaveToFile() {
        if (generatedReport == null || generatedReport.trim().isEmpty()) {
            showAlert("Save Error", "No report generated to save. Please generate a report first.");
            return;
        }

        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save Medical Report");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Text Files", "*.txt"),
                new FileChooser.ExtensionFilter("All Files", "*.*")
        );

        // Set default file name
        String email = txtEmail.getText().trim();
        String reportType = (String) tgReportType.getSelectedToggle().getUserData();
        String defaultFileName = email + "_" + reportType.toLowerCase() + "_report.txt";
        fileChooser.setInitialFileName(defaultFileName);

        File file = fileChooser.showSaveDialog(dialogStage);
        if (file != null) {
            try (FileWriter writer = new FileWriter(file)) {
                writer.write(generatedReport);
                showAlert("Success", "Report saved successfully to: " + file.getAbsolutePath());
            } catch (IOException e) {
                showAlert("Save Error", "Error saving file: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    @FXML
    private void handleCancel() {
        dialogStage.close();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void showErrorAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
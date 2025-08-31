package lk.dp.healthcare.healthcare.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import lk.dp.healthcare.healthcare.model.ReportsData;
import lk.dp.healthcare.healthcare.security.Permission;
import lk.dp.healthcare.healthcare.security.SessionContext;


import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ReportsController {

    @FXML private ComboBox<String> cmbReportType;
    @FXML private DatePicker dpStartDate;
    @FXML private DatePicker dpEndDate;
    @FXML private ComboBox<String> cmbFormat;
    @FXML private Label txtTotalAppointments;
    @FXML private Label txtTotalRevenue;
    @FXML private Label txtNewPatients;
    @FXML private Label txtDoctorUtilization;
    @FXML private LineChart<String, Number> chartAppointmentsTrend;
    @FXML private BarChart<String, Number> chartRevenueByDept;
    @FXML private TableView<ReportsData> tblReportData;
    @FXML private Label lblLastGenerated;

    private ObservableList<ReportsData> reportDataList;

    @FXML
    public void initialize() {
        setupDatePickers();
        setupComboBoxes();
        setupTableColumns();
        loadSampleData();
        updateCharts();
        updateMetrics();
    }

    private void setupDatePickers() {
        dpStartDate.setValue(LocalDate.now().minusMonths(1));
        dpEndDate.setValue(LocalDate.now());
    }

    private void setupComboBoxes() {
        cmbReportType.getSelectionModel().selectFirst();
        cmbFormat.getSelectionModel().selectFirst();
    }

    private void setupTableColumns() {
        tblReportData.getColumns().get(0).setCellValueFactory(new PropertyValueFactory<>("date"));
        tblReportData.getColumns().get(1).setCellValueFactory(new PropertyValueFactory<>("category"));
        tblReportData.getColumns().get(2).setCellValueFactory(new PropertyValueFactory<>("description"));
        tblReportData.getColumns().get(3).setCellValueFactory(new PropertyValueFactory<>("amount"));
        tblReportData.getColumns().get(4).setCellValueFactory(new PropertyValueFactory<>("count"));
        tblReportData.getColumns().get(5).setCellValueFactory(new PropertyValueFactory<>("status"));
    }

    private void loadSampleData() {
        // TODO: Replace with actual data from database
        reportDataList = FXCollections.observableArrayList(
                new ReportsData("2024-01-15", "Appointments", "General Checkups", 125000.00, 25, "Completed"),
                new ReportsData("2024-01-15", "Pharmacy", "Medication Sales", 75000.00, 18, "Completed"),
                new ReportsData("2024-01-16", "Appointments", "Specialist Consultations", 200000.00, 15, "Completed"),
                new ReportsData("2024-01-16", "Lab", "Diagnostic Tests", 50000.00, 12, "Completed"),
                new ReportsData("2024-01-17", "Appointments", "Follow-up Visits", 80000.00, 20, "Completed")
        );
        tblReportData.setItems(reportDataList);
    }

    private void updateMetrics() {
        // Calculate metrics from data
        int totalAppointments = reportDataList.stream()
                .filter(rd -> "Appointments".equals(rd.getCategory()))
                .mapToInt(ReportsData::getCount)
                .sum();

        double totalRevenue = reportDataList.stream()
                .mapToDouble(ReportsData::getAmount)
                .sum();

        int newPatients = 12; // This would come from patient registration data
        double doctorUtilization = 78.5; // This would come from scheduling data

        txtTotalAppointments.setText(String.valueOf(totalAppointments));
        txtTotalRevenue.setText(String.format("LKR %.2f", totalRevenue));
        txtNewPatients.setText(String.valueOf(newPatients));
        txtDoctorUtilization.setText(String.format("%.1f%%", doctorUtilization));
    }

    private void updateCharts() {
        // Update appointments trend chart
        chartAppointmentsTrend.getData().clear();
        XYChart.Series<String, Number> appointmentsSeries = new XYChart.Series<>();
        appointmentsSeries.setName("Appointments");
        appointmentsSeries.getData().add(new XYChart.Data<>("Jan", 120));
        appointmentsSeries.getData().add(new XYChart.Data<>("Feb", 150));
        appointmentsSeries.getData().add(new XYChart.Data<>("Mar", 180));
        appointmentsSeries.getData().add(new XYChart.Data<>("Apr", 210));
        appointmentsSeries.getData().add(new XYChart.Data<>("May", 190));
        appointmentsSeries.getData().add(new XYChart.Data<>("Jun", 220));
        chartAppointmentsTrend.getData().add(appointmentsSeries);

        // Update revenue by department chart
        chartRevenueByDept.getData().clear();
        XYChart.Series<String, Number> revenueSeries = new XYChart.Series<>();
        revenueSeries.setName("Revenue (LKR)");
        revenueSeries.getData().add(new XYChart.Data<>("Consultation", 450000));
        revenueSeries.getData().add(new XYChart.Data<>("Pharmacy", 280000));
        revenueSeries.getData().add(new XYChart.Data<>("Laboratory", 150000));
        revenueSeries.getData().add(new XYChart.Data<>("Procedures", 320000));
        revenueSeries.getData().add(new XYChart.Data<>("Other", 80000));
        chartRevenueByDept.getData().add(revenueSeries);
    }

    @FXML
    private void handleGeneratePatientReport() {
        if (!SessionContext.has(Permission.GENERATE_REPORTS)) {
            showError("Only users with report privileges can generate reports.");
            return;
        }

        try{
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/lk/dp/healthcare/healthcare/view/dialog-box/medical-report-dialog.fxml"));
            Parent root = loader.load();

            Stage dialogStage = new Stage();
            dialogStage.setTitle("Add new Bill");

            Scene scene = new Scene(root);
            dialogStage.setScene(scene);

            dialogStage.show();

        }catch (IOException e) {
            e.printStackTrace();
            //showAlert("Error", "Failed to load patient dialog: " + e.getMessage());
        }
    }

//    @FXML
//    private void handleGeneratePatientReport() {
//        String reportType = cmbReportType.getValue();
//        LocalDate startDate = dpStartDate.getValue();
//        LocalDate endDate = dpEndDate.getValue();
//        String format = cmbFormat.getValue();
//
//        if (startDate == null || endDate == null) {
//            showAlert("Error", "Please select a valid date range.");
//            return;
//        }
//
//        if (startDate.isAfter(endDate)) {
//            showAlert("Error", "Start date cannot be after end date.");
//            return;
//        }
//
//        // Generate report based on selected parameters
//        generateReport(reportType, startDate, endDate, format);
//
//
//
//        showAlert("Success", String.format("Generated %s report for %s to %s in %s format.",
//                reportType, startDate, endDate, format));
//    }

    @FXML
    private void handleExportAll() {
        // Export all reports
        showAlert("Export", "All reports exported successfully.");
    }

    @FXML
    private void handleApplyFilters() {
        // Apply filters and refresh data
        loadSampleData(); // Replace with actual filtered data loading
        updateMetrics();
        updateCharts();
        showAlert("Filters Applied", "Report data filtered successfully.");
    }

    @FXML
    private void handleDailySummary() {
        dpStartDate.setValue(LocalDate.now());
        dpEndDate.setValue(LocalDate.now());
        cmbReportType.getSelectionModel().select("Appointment Reports");
        handleApplyFilters();
    }

    @FXML
    private void handleWeeklyReport() {
        dpStartDate.setValue(LocalDate.now().minusWeeks(1));
        dpEndDate.setValue(LocalDate.now());
        cmbReportType.getSelectionModel().select("Financial Reports");
        handleApplyFilters();
    }

    @FXML
    private void handleMonthlyAnalysis() {
        dpStartDate.setValue(LocalDate.now().minusMonths(1));
        dpEndDate.setValue(LocalDate.now());
        cmbReportType.getSelectionModel().select("Patient Statistics");
        handleApplyFilters();
    }

    @FXML
    private void handleYearlyOverview() {
        dpStartDate.setValue(LocalDate.now().minusYears(1));
        dpEndDate.setValue(LocalDate.now());
        cmbReportType.getSelectionModel().select("Custom Reports");
        handleApplyFilters();
    }

    @FXML
    private void handlePrintPreview() {
        showAlert("Print Preview", "Opening print preview...");
    }

    @FXML
    private void handleSaveTemplate() {
        showAlert("Save Template", "Report template saved successfully.");
    }

    private void generateReport(String reportType, LocalDate startDate, LocalDate endDate, String format) {
        // TODO: Implement actual report generation logic
        System.out.printf("Generating %s report from %s to %s in %s format%n",
                reportType, startDate, endDate, format);

        // This would typically:
        // 1. Query database for the specified date range
        // 2. Process and format the data
        // 3. Generate PDF/Excel/CSV file
        // 4. Optionally save or download the report
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    private void showError(String msg) {
        new Alert(Alert.AlertType.ERROR, msg, ButtonType.OK).showAndWait();

    }
}
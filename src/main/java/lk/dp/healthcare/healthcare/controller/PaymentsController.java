package lk.dp.healthcare.healthcare.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import lk.dp.healthcare.healthcare.biling.BillingSystem;
import lk.dp.healthcare.healthcare.controller.dialog_box.AddBillingDialogController;
import lk.dp.healthcare.healthcare.model.Payment;
import lk.dp.healthcare.healthcare.security.Permission;
import lk.dp.healthcare.healthcare.security.SessionContext;

import java.io.IOException;
import java.time.LocalDate;
import java.util.Optional;



public class PaymentsController {

    // Filter & Search controls
    @FXML private TextField txtSearch;
    @FXML private DatePicker dpFromDate;
    @FXML private DatePicker dpToDate;
    @FXML private ComboBox<String> cmbStatus;
    @FXML private ComboBox<String> cmbMethod;

    // Table
    @FXML private TableView<Payment> tblPayments;

    // Stats (use Label now)
    @FXML private Label txtTotalRevenue;
    @FXML private Label txtPendingPayments;
    @FXML private Label txtCompletedPayments;
    @FXML private Label txtTodayRevenue;

    // Charts
    @FXML private PieChart chartPaymentMethods;
    @FXML private BarChart<String, Number> chartRevenueTrend;

    private ObservableList<Payment> paymentsList;
    private FilteredList<Payment> filteredPayments;

    @FXML
    public void initialize() {
        setupTableColumns();
        loadFilterOptions();
        setupDatePickers();
        loadPayments();
        setupSearchFilter();
        updateStatistics();
        setupCharts();
    }

    private void setupTableColumns() {
        tblPayments.getColumns().get(0).setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("paymentId"));
        tblPayments.getColumns().get(1).setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("patientName"));
        tblPayments.getColumns().get(2).setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("appointmentId"));
        tblPayments.getColumns().get(3).setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("paymentDate"));
        tblPayments.getColumns().get(4).setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("amount"));
        tblPayments.getColumns().get(5).setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("paymentMethod"));
        tblPayments.getColumns().get(6).setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("status"));
        tblPayments.getColumns().get(7).setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("invoiceNumber"));
    }

    private void loadFilterOptions() {
        cmbStatus.setItems(FXCollections.observableArrayList("All", "Pending", "Completed", "Failed", "Refunded"));
        cmbStatus.getSelectionModel().selectFirst();

        cmbMethod.setItems(FXCollections.observableArrayList("All Methods", "Cash", "Credit Card", "Debit Card", "Bank Transfer", "Mobile Payment"));
        cmbMethod.getSelectionModel().selectFirst();
    }

    private void setupDatePickers() {
        dpFromDate.setValue(LocalDate.now().minusMonths(1));
        dpToDate.setValue(LocalDate.now());
    }

    private void loadPayments() {
        paymentsList = FXCollections.observableArrayList(
                new Payment("PAY001", "John Doe", "APT001", LocalDate.now(), 2500.00, "Cash", "Completed", "INV001"),
                new Payment("PAY002", "Jane Smith", "APT002", LocalDate.now(), 3000.00, "Credit Card", "Completed", "INV002"),
                new Payment("PAY003", "Mike Johnson", "APT003", LocalDate.now().minusDays(1), 2000.00, "Bank Transfer", "Pending", "INV003"),
                new Payment("PAY004", "Sarah Wilson", "APT004", LocalDate.now().minusDays(2), 3500.00, "Debit Card", "Completed", "INV004"),
                new Payment("PAY005", "David Brown", "APT005", LocalDate.now().minusDays(3), 4000.00, "Mobile Payment", "Failed", "INV005")
        );

        filteredPayments = new FilteredList<>(paymentsList, p -> true);
        SortedList<Payment> sortedPayments = new SortedList<>(filteredPayments);
        sortedPayments.comparatorProperty().bind(tblPayments.comparatorProperty());
        tblPayments.setItems(sortedPayments);
    }

    private void setupSearchFilter() {
        txtSearch.textProperty().addListener((obs, oldVal, newVal) -> filterPayments());
        dpFromDate.valueProperty().addListener((obs, oldVal, newVal) -> filterPayments());
        dpToDate.valueProperty().addListener((obs, oldVal, newVal) -> filterPayments());
        cmbStatus.valueProperty().addListener((obs, oldVal, newVal) -> filterPayments());
        cmbMethod.valueProperty().addListener((obs, oldVal, newVal) -> filterPayments());
    }

    private void filterPayments() {
        filteredPayments.setPredicate(payment -> {
            String searchTerm = txtSearch.getText().toLowerCase();
            LocalDate fromDate = dpFromDate.getValue();
            LocalDate toDate = dpToDate.getValue();
            String selectedStatus = cmbStatus.getValue();
            String selectedMethod = cmbMethod.getValue();

            boolean matchesSearch = searchTerm.isEmpty() ||
                    payment.getPaymentId().toLowerCase().contains(searchTerm) ||
                    payment.getPatientName().toLowerCase().contains(searchTerm) ||
                    payment.getInvoiceNumber().toLowerCase().contains(searchTerm);

            boolean matchesDate = (fromDate == null || !payment.getPaymentDate().isBefore(fromDate)) &&
                    (toDate == null || !payment.getPaymentDate().isAfter(toDate));

            boolean matchesStatus = selectedStatus == null || selectedStatus.equals("All") || selectedStatus.equals(payment.getStatus());
            boolean matchesMethod = selectedMethod == null || selectedMethod.equals("All Methods") || selectedMethod.equals(payment.getPaymentMethod());

            return matchesSearch && matchesDate && matchesStatus && matchesMethod;
        });
        updateStatistics();
        updateCharts();
    }

    private void updateStatistics() {
        double totalRevenue = paymentsList.stream()
                .filter(p -> "Completed".equals(p.getStatus()))
                .mapToDouble(Payment::getAmount)
                .sum();

        long pending = paymentsList.stream().filter(p -> "Pending".equals(p.getStatus())).count();
        long completed = paymentsList.stream().filter(p -> "Completed".equals(p.getStatus())).count();

        double todayRevenue = paymentsList.stream()
                .filter(p -> "Completed".equals(p.getStatus()) && p.getPaymentDate().equals(LocalDate.now()))
                .mapToDouble(Payment::getAmount)
                .sum();

        txtTotalRevenue.setText(String.format("LKR %.2f", totalRevenue));
        txtPendingPayments.setText(String.valueOf(pending));
        txtCompletedPayments.setText(String.valueOf(completed));
        txtTodayRevenue.setText(String.format("LKR %.2f", todayRevenue));
    }

    private void setupCharts() {
        updateCharts();
    }

    private void updateCharts() {
        chartPaymentMethods.getData().clear();
        chartPaymentMethods.getData().addAll(
                new PieChart.Data("Cash", 45),
                new PieChart.Data("Credit Card", 25),
                new PieChart.Data("Debit Card", 15),
                new PieChart.Data("Bank Transfer", 10),
                new PieChart.Data("Mobile Payment", 5)
        );

        chartRevenueTrend.getData().clear();
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.getData().add(new XYChart.Data<>("Jan", 120000));
        series.getData().add(new XYChart.Data<>("Feb", 150000));
        series.getData().add(new XYChart.Data<>("Mar", 180000));
        series.getData().add(new XYChart.Data<>("Apr", 210000));
        series.getData().add(new XYChart.Data<>("May", 190000));
        series.getData().add(new XYChart.Data<>("Jun", 220000));
        chartRevenueTrend.getData().add(series);
    }

    @FXML
    private void handleNewPayment() {

        if (!SessionContext.has(Permission.GENERATE_REPORTS)) {
            showError("Only users with report privileges can generate reports.");
            return;
        }

        try{
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/lk/dp/healthcare/healthcare/view/dialog-box/add-new-biling-record-dialog.fxml"));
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
    @FXML private void handleProcessBatch() { System.out.println("Process batch payments"); }
    @FXML private void handleSearch() { filterPayments(); }
    @FXML private void handleClearFilters() {
        txtSearch.clear();
        dpFromDate.setValue(LocalDate.now().minusMonths(1));
        dpToDate.setValue(LocalDate.now());
        cmbStatus.getSelectionModel().selectFirst();
        cmbMethod.getSelectionModel().selectFirst();
        filterPayments();
    }
    @FXML private void handleRefresh() { loadPayments(); updateStatistics(); updateCharts(); }
    @FXML private void handleGenerateReport() { System.out.println("Generate payment report"); }
    @FXML private void handleExportExcel() { System.out.println("Export to Excel"); }

    private void showError(String msg) {
        new Alert(Alert.AlertType.ERROR, msg, ButtonType.OK).showAndWait();

    }
}

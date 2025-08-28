package lk.dp.healthcare.healthcare.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.Callback;
import lk.dp.healthcare.healthcare.controller.dialog_box.AddPatientDialogController;
import lk.dp.healthcare.healthcare.model.Patient;

import lk.dp.healthcare.healthcare.security.Permission;
import lk.dp.healthcare.healthcare.security.SessionContext;
import org.w3c.dom.Text;

import java.io.IOException;
import java.time.LocalDate;

public class PatientsController {

    @FXML private TextField txtSearch;
    @FXML private ComboBox<String> cmbStatus;
    @FXML private ComboBox<String> cmbDoctor;
    @FXML private TableView<Patient> tblPatients;
    @FXML private Label txtTotalPatients;
    @FXML private Label txtActivePatients;
    @FXML private Label txtInactivePatients;


    private ObservableList<Patient> patientsList;
    private FilteredList<Patient> filteredPatients;
    private Callback<TableColumn<Patient, String>, TableCell<Patient, String>> actionButtonFactory;

    @FXML
    public void initialize() {
        setupTableColumns();
        setupActionButtons();
        loadFilterOptions();
        loadPatients();
        setupSearchFilter();
        updateStatistics();
    }

    private void setupTableColumns() {
        tblPatients.getColumns().get(0).setCellValueFactory(new PropertyValueFactory<>("patientId"));
        tblPatients.getColumns().get(1).setCellValueFactory(new PropertyValueFactory<>("fullName"));
        tblPatients.getColumns().get(2).setCellValueFactory(new PropertyValueFactory<>("nic"));
        tblPatients.getColumns().get(3).setCellValueFactory(new PropertyValueFactory<>("phone"));
        tblPatients.getColumns().get(4).setCellValueFactory(new PropertyValueFactory<>("age"));
        tblPatients.getColumns().get(5).setCellValueFactory(new PropertyValueFactory<>("gender"));
        tblPatients.getColumns().get(6).setCellValueFactory(new PropertyValueFactory<>("status"));
    }

    private void setupActionButtons() {
        actionButtonFactory = new Callback<>() {
            @Override
            public TableCell<Patient, String> call(TableColumn<Patient, String> param) {
                return new TableCell<>() {
                    final Button btnView = new Button("View");
                    final Button btnEdit = new Button("Edit");
                    final Button btnHistory = new Button("History");
                    final HBox pane = new HBox(5, btnView, btnEdit, btnHistory);

                    {
                        btnView.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-size: 11px;");
                        btnEdit.setStyle("-fx-background-color: #f39c12; -fx-text-fill: white; -fx-font-size: 11px;");
                        btnHistory.setStyle("-fx-background-color: #9b59b6; -fx-text-fill: white; -fx-font-size: 11px;");

                        btnView.setOnAction(event -> {
                            Patient patient = getTableView().getItems().get(getIndex());
                            handleViewPatient(patient);
                        });

                        btnEdit.setOnAction(event -> {
                            Patient patient = getTableView().getItems().get(getIndex());
                            handleEditPatient(patient);
                        });

                        btnHistory.setOnAction(event -> {
                            Patient patient = getTableView().getItems().get(getIndex());
                            handleViewHistory(patient);
                        });
                    }

                    @Override
                    protected void updateItem(String item, boolean empty) {
                        super.updateItem(item, empty);
                        if (empty) {
                            setGraphic(null);
                        } else {
                            setGraphic(pane);
                        }
                    }
                };
            }
        };
    }

    private void loadFilterOptions() {
        // Load status options
        ObservableList<String> statusOptions = FXCollections.observableArrayList(
                "All", "Active", "Inactive", "New", "Regular"
        );
        cmbStatus.setItems(statusOptions);
        cmbStatus.getSelectionModel().selectFirst();

        // Load doctor options (replace with actual doctor list)
        ObservableList<String> doctorOptions = FXCollections.observableArrayList(
                "All Doctors", "Dr. Smith", "Dr. Johnson", "Dr. Williams"
        );
        cmbDoctor.setItems(doctorOptions);
        cmbDoctor.getSelectionModel().selectFirst();
    }

    private void loadPatients() {
        patientsList = FXCollections.observableArrayList(
                new Patient("P001", "John Doe", "901234567V",
                        LocalDate.of(1988, 5, 14), 35, "Male", "0771234567",
                        "john.doe@mail.com", "123 Main St, Colombo",
                        "Mary Doe", "0779876543", "Wife",
                        "O+", "Peanuts", "Diabetes", "Active"),

                new Patient("P002", "Jane Smith", "902345678V",
                        LocalDate.of(1995, 8, 22), 28, "Female", "0777654321",
                        "jane.smith@mail.com", "45 Park Ave, Kandy",
                        "Paul Smith", "0774567890", "Husband",
                        "A+", "None", "Asthma", "Active"),

                new Patient("P003", "Mike Johnson", "903456789V",
                        LocalDate.of(1978, 3, 5), 45, "Male", "0771122334",
                        "mike.johnson@mail.com", "78 High St, Galle",
                        "Emma Johnson", "0776543210", "Daughter",
                        "B+", "Penicillin", "Hypertension", "Inactive"),

                new Patient("P004", "Sarah Wilson", "904567890V",
                        LocalDate.of(2001, 12, 10), 22, "Female", "0772233445",
                        "sarah.wilson@mail.com", "9 Lake Rd, Jaffna",
                        "Tom Wilson", "0773334445", "Father",
                        "AB+", "Seafood", "None", "New"),

                new Patient("P005", "David Brown", "905678901V",
                        LocalDate.of(1963, 7, 30), 60, "Male", "0773344556",
                        "david.brown@mail.com", "34 Temple Ln, Matara",
                        "Lisa Brown", "0778889990", "Wife",
                        "O-", "None", "Arthritis", "Regular")
        );

        filteredPatients = new FilteredList<>(patientsList, p -> true);
        SortedList<Patient> sortedPatients = new SortedList<>(filteredPatients);
        sortedPatients.comparatorProperty().bind(tblPatients.comparatorProperty());
        tblPatients.setItems(sortedPatients);
    }


    private void setupSearchFilter() {
        txtSearch.textProperty().addListener((observable, oldValue, newValue) -> {
            filterPatients();
        });

        cmbStatus.valueProperty().addListener((observable, oldValue, newValue) -> {
            filterPatients();
        });

        cmbDoctor.valueProperty().addListener((observable, oldValue, newValue) -> {
            filterPatients();
        });
    }

    private void filterPatients() {
        filteredPatients.setPredicate(patient -> {
            String searchTerm = txtSearch.getText().toLowerCase();
            String selectedStatus = cmbStatus.getValue();
            String selectedDoctor = cmbDoctor.getValue();

            // Search filter
            boolean matchesSearch = searchTerm.isEmpty() ||
                    patient.getPatientId().toLowerCase().contains(searchTerm) ||
                    patient.getFullName().toLowerCase().contains(searchTerm) ||
                    patient.getNic().toLowerCase().contains(searchTerm) ||
                    patient.getPhone().toLowerCase().contains(searchTerm);

            // Status filter
            boolean matchesStatus = selectedStatus == null || selectedStatus.equals("All") ||
                    selectedStatus.equals(patient.getStatus());

            // Doctor filter (you'll need to implement this based on your data structure)
            boolean matchesDoctor = selectedDoctor == null || selectedDoctor.equals("All Doctors");

            return matchesSearch && matchesStatus && matchesDoctor;
        });
        updateStatistics();
    }

    private void updateStatistics() {
        long total = patientsList.size();
        long active = patientsList.stream().filter(p -> "Active".equals(p.getStatus())).count();
        long inactive = patientsList.stream().filter(p -> "Inactive".equals(p.getStatus())).count();

        txtTotalPatients.setText(String.valueOf(total));
        txtActivePatients.setText(String.valueOf(active));
        txtInactivePatients.setText(String.valueOf(inactive));






    }

    @FXML
    private void handleAddPatient() {

        if (!SessionContext.has(Permission.GENERATE_REPORTS)) {
            showError("Only users with report privileges can generate reports.");
            return;
        }
        try {
            // Load the dialog FXML
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/lk/dp/healthcare/healthcare/view/dialog-box/add-patient-dialog.fxml"));
            Parent root = loader.load();

            // Create the dialog stage
            Stage dialogStage = new Stage();
            dialogStage.setTitle("Add New Patient");
            dialogStage.initModality(Modality.WINDOW_MODAL);
            dialogStage.initOwner(tblPatients.getScene().getWindow());

            Scene scene = new Scene(root);
            dialogStage.setScene(scene);

            // Set the controller reference
            AddPatientDialogController controller = loader.getController();
            controller.setDialogStage(dialogStage);

            // Show the dialog and wait for response
            dialogStage.showAndWait();

            if (controller.isSaveClicked()) {
                Patient newPatient = controller.getPatientData();
                // Save the new patient to database
                savePatient(newPatient);
                // Refresh the table
                loadPatients();

                showAlert("Success", "Patient added successfully!");
            }

        } catch (IOException e) {
            e.printStackTrace();
            showAlert("Error", "Failed to load patient dialog: " + e.getMessage());
        }
    }

    private void savePatient(Patient patient) {
        // TODO: Implement actual save to database
        System.out.println("Saving patient: " + patient.getFullName());
        // Add to the observable list for immediate UI update
        patientsList.add(patient);
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML
    private void handleSearch() {
        filterPatients();
    }

    @FXML
    private void handleClearFilters() {
        txtSearch.clear();
        cmbStatus.getSelectionModel().selectFirst();
        cmbDoctor.getSelectionModel().selectFirst();
        filterPatients();
    }

    @FXML
    private void handleRefresh() {
        loadPatients();
        updateStatistics();
    }

    @FXML
    private void handlePrint() {
        System.out.println("Print patient list");
    }

    @FXML
    private void handleExport() {
        System.out.println("Export patient data");
    }

    private void handleViewPatient(Patient patient) {
        System.out.println("Viewing patient: " + patient.getFullName());
    }

    private void handleEditPatient(Patient patient) {
        System.out.println("Editing patient: " + patient.getFullName());
    }

    private void handleViewHistory(Patient patient) {
        System.out.println("Viewing history for: " + patient.getFullName());
    }

    private void showError(String msg) {
        new Alert(Alert.AlertType.ERROR, msg, ButtonType.OK).showAndWait();

    }
}

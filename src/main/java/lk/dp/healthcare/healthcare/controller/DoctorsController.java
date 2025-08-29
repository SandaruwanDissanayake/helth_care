package lk.dp.healthcare.healthcare.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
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
import lk.dp.healthcare.healthcare.controller.dialog_box.AddDoctorDialogController;
import lk.dp.healthcare.healthcare.database.DatabaseConnection;
import lk.dp.healthcare.healthcare.model.Doctor;
import lk.dp.healthcare.healthcare.util.PasswordUtils;

import java.io.IOException;
import java.sql.*;
import java.util.UUID;

public class DoctorsController {

    @FXML private TextField txtSearch;
    @FXML private ComboBox<String> cmbSpecialization;
    @FXML private TableView<Doctor> tblDoctors;
    @FXML

    private ObservableList<Doctor> doctorsList;
    private Callback<TableColumn<Doctor, String>, TableCell<Doctor, String>> actionButtonFactory;


    @FXML
    public void initialize() {
        setupTableColumns();
        setupActionButtons();
        loadSpecializations();
        loadDoctors();
    }

    private void setupTableColumns() {
        tblDoctors.getColumns().get(0).setCellValueFactory(new PropertyValueFactory<>("doctorId"));
        tblDoctors.getColumns().get(1).setCellValueFactory(new PropertyValueFactory<>("fullName"));
        tblDoctors.getColumns().get(2).setCellValueFactory(new PropertyValueFactory<>("specialization"));
        tblDoctors.getColumns().get(3).setCellValueFactory(new PropertyValueFactory<>("contact"));
        tblDoctors.getColumns().get(4).setCellValueFactory(new PropertyValueFactory<>("availability"));

        tblDoctors.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
    }

    private void setupActionButtons() {
        actionButtonFactory = new Callback<>() {
            @Override
            public TableCell<Doctor, String> call(TableColumn<Doctor, String> param) {
                return new TableCell<>() {
                    final Button btnEdit = new Button("Edit");
                    final Button btnDelete = new Button("Delete");
                    final HBox pane = new HBox(5, btnEdit, btnDelete);

                    {
                        btnEdit.setStyle("-fx-background-color: #3498db; -fx-text-fill: white;");
                        btnDelete.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white;");

                        btnEdit.setOnAction(event -> {
                            Doctor doctor = getTableView().getItems().get(getIndex());
                            handleEdit(doctor);
                        });

                        btnDelete.setOnAction(event -> {
                            Doctor doctor = getTableView().getItems().get(getIndex());
                            handleDelete(doctor);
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

    private void loadSpecializations() {
        // Load specializations from database or hardcoded list
        ObservableList<String> specializations = FXCollections.observableArrayList(
                "Cardiology", "Neurology", "Pediatrics", "Orthopedics", "General"
        );
        cmbSpecialization.setItems(specializations);
    }

    private void loadDoctors() {
        // TODO: Replace with actual data loading from database/service
        doctorsList = FXCollections.observableArrayList(
                new Doctor("D001", "Dr. John Smith", "Cardiology", "0771234567",
                        "john.smith@hospital.com", "MBBS, MD", 15,
                        "Weekdays", 5000.00, "Active"),

                new Doctor("D002", "Dr. Emily Johnson", "Neurology", "0777654321",
                        "emily.johnson@hospital.com", "MBBS, DM", 12,
                        "Weekends", 6000.00, "Active"),

                new Doctor("D003", "Dr. Michael Williams", "Pediatrics", "0771122334",
                        "michael.williams@hospital.com", "MBBS, DCH", 10,
                        "Weekdays", 4500.00, "On Leave")
        );

        tblDoctors.setItems(doctorsList);
    }


    @FXML
    private void handleAddDoctor() {
        try {
            // Load the dialog FXML
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/lk/dp/healthcare/healthcare/view/dialog-box/add-doctor-dialog.fxml"));
            Parent root = loader.load();

            // Create the dialog stage
            Stage dialogStage = new Stage();
            dialogStage.setTitle("Add New Doctor");
            dialogStage.initModality(Modality.WINDOW_MODAL);
            dialogStage.initOwner(tblDoctors.getScene().getWindow());

            Scene scene = new Scene(root);
            dialogStage.setScene(scene);

            // Set the controller reference
            AddDoctorDialogController controller = loader.getController();
            controller.setDialogStage(dialogStage);

            // Show the dialog and wait for response
            dialogStage.showAndWait();

            if (controller.isSaveClicked()) {
                Doctor newDoctor = controller.getDoctorData();
                // Save the new doctor to database
                saveDoctor(newDoctor);
                // Refresh the table
                loadDoctors();

                showAlert("Success", "Doctor added successfully!");
            }

        } catch (IOException e) {
            e.printStackTrace();
            showAlert("Error", "Failed to load doctor dialog: " + e.getMessage());
        }
    }

    private void saveDoctor(Doctor doctor) {
        Connection conn = null;
        PreparedStatement userPs = null;
        PreparedStatement doctorPs = null;

        try {
            conn = DatabaseConnection.getConnection();
            conn.setAutoCommit(false); // Start transaction

            String password="abc";

            String hashPassword= PasswordUtils.hash(password);

            // First insert into USEFS table
            String userSql = "INSERT INTO users (email, password, role, fullname) VALUES (?, ?, ?, ?)";
            userPs = conn.prepareStatement(userSql, Statement.RETURN_GENERATED_KEYS);
            userPs.setString(1, doctor.getEmail());
            userPs.setString(2, hashPassword); // Make sure to hash the password first!
            userPs.setString(3, "doctor");
            userPs.setString(4, doctor.getFullName());

            int userRows = userPs.executeUpdate();

            // Get the generated user ID
            int userId = -1;
            ResultSet rs = userPs.getGeneratedKeys();
            if (rs.next()) {
                userId = rs.getInt(1);
            }

            if (userId == -1) {
                throw new SQLException("Failed to get user ID");
            }

            // Then insert into doctor_details table
            String doctorSql = "INSERT INTO doctor_details (users_id, doctor_id, specialization, contact, email, quilfication, experience, availability, fee) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
            doctorPs = conn.prepareStatement(doctorSql);
            doctorPs.setInt(1, userId);
            doctorPs.setString(2, doctor.getDoctorId());
            doctorPs.setString(3, doctor.getSpecialization());
            doctorPs.setString(4, doctor.getContact());
            doctorPs.setString(5, doctor.getEmail());
            doctorPs.setString(6, doctor.getQualifications());
            doctorPs.setString(7, String.valueOf(doctor.getExperience()));
            doctorPs.setString(8, doctor.getAvailability());
            doctorPs.setString(9, String.valueOf(doctor.getConsultationFee()));

            int doctorRows = doctorPs.executeUpdate();

            conn.commit(); // Commit transaction
            System.out.println("Doctor saved successfully: " + doctor.getFullName() + " (" + doctor.getSpecialization() + ")");

            // Add to the observable list for immediate UI update
            doctorsList.add(doctor);

        } catch (SQLException e) {
            try {
                if (conn != null) {
                    conn.rollback(); // Rollback if any error occurs
                }
            } catch (SQLException rollbackEx) {
                System.out.println("Rollback failed: " + rollbackEx.getMessage());
            }
            System.out.println("Error saving doctor: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Close resources
            try {
                if (userPs != null) userPs.close();
                if (doctorPs != null) doctorPs.close();
                if (conn != null) {
                    conn.setAutoCommit(true); // Reset auto-commit
                    conn.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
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
        String searchTerm = txtSearch.getText().toLowerCase();
        String specialization = cmbSpecialization.getValue();

        if ((searchTerm == null || searchTerm.isEmpty()) && specialization == null) {
            tblDoctors.setItems(doctorsList);
            return;
        }

        ObservableList<Doctor> filteredList = FXCollections.observableArrayList();
        for (Doctor doctor : doctorsList) {
            boolean matchesSearch = searchTerm == null || searchTerm.isEmpty() ||
                    doctor.getFullName().toLowerCase().contains(searchTerm);
            boolean matchesSpecialization = specialization == null ||
                    specialization.equals(doctor.getSpecialization());

            if (matchesSearch && matchesSpecialization) {
                filteredList.add(doctor);
            }
        }

        tblDoctors.setItems(filteredList);
    }

    @FXML
    private void handleClearFilters() {
        txtSearch.clear();
        cmbSpecialization.getSelectionModel().clearSelection();
        tblDoctors.setItems(doctorsList);
    }

    @FXML
    private void handlePrint() {
        // Implement print functionality
        System.out.println("Print doctor list");
    }

    @FXML
    private void handleExport() {
        // Implement export functionality
        System.out.println("Export doctor data");
    }

    private void handleEdit(Doctor doctor) {
        // Open edit dialog for selected doctor
        System.out.println("Editing doctor: " + doctor);
    }

    private void handleDelete(Doctor doctor) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirm Deletion");
        alert.setHeaderText("Delete Doctor");
        alert.setContentText("Are you sure you want to delete " + doctor.getFullName() + "?");

        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                doctorsList.remove(doctor);
                System.out.println("Deleted doctor: " + doctor);
                // TODO: Remove from database
            }
        });
    }
}
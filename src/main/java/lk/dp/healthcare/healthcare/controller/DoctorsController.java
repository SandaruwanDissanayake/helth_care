package lk.dp.healthcare.healthcare.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.util.Callback;
import lk.dp.healthcare.healthcare.model.Doctor;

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
        tblDoctors.getColumns().get(0).setCellValueFactory(new PropertyValueFactory<>("id"));
        tblDoctors.getColumns().get(1).setCellValueFactory(new PropertyValueFactory<>("name"));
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
                new Doctor("D001", "Dr. Smith", "Cardiology", "0771234567", "Weekdays"),
                new Doctor("D002", "Dr. Johnson", "Neurology", "0777654321", "Weekends"),
                new Doctor("D003", "Dr. Williams", "Pediatrics", "0771122334", "Weekdays")
        );
        tblDoctors.setItems(doctorsList);
    }

    @FXML
    private void handleAddDoctor() {
        // Open add doctor dialog
        System.out.println("Add doctor clicked");
        // Implement dialog to add new doctor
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
                    doctor.getName().toLowerCase().contains(searchTerm);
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
        alert.setContentText("Are you sure you want to delete " + doctor.getName() + "?");

        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                doctorsList.remove(doctor);
                System.out.println("Deleted doctor: " + doctor);
                // TODO: Remove from database
            }
        });
    }
}
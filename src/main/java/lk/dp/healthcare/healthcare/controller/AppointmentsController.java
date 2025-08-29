package lk.dp.healthcare.healthcare.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.Callback;
import lk.dp.healthcare.healthcare.controller.dialog_box.AppointmentDialogController;
import lk.dp.healthcare.healthcare.model.Appointment;


import java.io.IOException;

public class AppointmentsController {

    @FXML private TableView<Appointment> tblAppointments;

    @FXML
    private void handleNewAppointment() {
        try {
            // Load the dialog FXML
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/lk/dp/healthcare/healthcare/view/dialog-box/add-new-appoinment.fxml"));
            Parent root = loader.load();

            // Create the dialog stage
            Stage dialogStage = new Stage();
            dialogStage.setTitle("New Appointment");
            dialogStage.initModality(Modality.WINDOW_MODAL);
            dialogStage.initOwner(tblAppointments.getScene().getWindow());

            Scene scene = new Scene(root);
            dialogStage.setScene(scene);

            // Set the controller reference
            AppointmentDialogController controller = loader.getController();
            controller.setDialogStage(dialogStage);

            // Show the dialog and wait for response
            dialogStage.showAndWait();

            if (controller.isSaveClicked()) {
                Appointment newAppointment = controller.getAppointmentData();
                // Save the new appointment to database
                saveAppointment(newAppointment);
                // Refresh the table
                loadAppointments();

                showAlert("Success", "Appointment created successfully!");
            }

        } catch (IOException e) {
            e.printStackTrace();
            showAlert("Error", "Failed to load appointment dialog: " + e.getMessage());
        }
    }

    private void saveAppointment(Appointment appointment) {
        // TODO: Implement actual save to database
        System.out.println("Saving appointment: " + appointment.getPatientEmail() +
                " with " + appointment.getDoctorEmail() +
                " on " + appointment.getAppointmentDate());
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    // For action buttons in table
    private Callback<TableColumn<Appointment, String>, TableCell<Appointment, String>> actionButtonFactory;


    @FXML
    public void initialize() {
        setupTable();
        setupActionButtons();
        loadAppointments();
    }



    private void setupTable() {
        // Configure table properties
        tblAppointments.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
    }

    private void setupActionButtons() {
        actionButtonFactory = new Callback<>() {
            @Override
            public TableCell<Appointment, String> call(TableColumn<Appointment, String> param) {
                return new TableCell<>() {
                    final Button btnEdit = new Button("Edit");
                    final Button btnCancel = new Button("Cancel");
                    final HBox pane = new HBox(5, btnEdit, btnCancel);

                    {
                        btnEdit.setStyle("-fx-background-color: #3498db; -fx-text-fill: white;");
                        btnCancel.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white;");

                        btnEdit.setOnAction(event -> {
                            Appointment appointment = getTableView().getItems().get(getIndex());
                            handleEdit(appointment);
                        });

                        btnCancel.setOnAction(event -> {
                            Appointment appointment = getTableView().getItems().get(getIndex());
                            handleCancel(appointment);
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

    private void loadAppointments() {
        // TODO: Load appointments from your data source
        // tblAppointments.setItems(yourObservableList);
    }

    private void handleEdit(Appointment appointment) {
        // TODO: Implement edit functionality
        System.out.println("Editing appointment: " + appointment);
    }

    private void handleCancel(Appointment appointment) {
        // TODO: Implement cancel functionality
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirm Cancellation");
        alert.setHeaderText("Cancel Appointment");
        alert.setContentText("Are you sure you want to cancel this appointment?");

        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                System.out.println("Cancelled appointment: " + appointment);
            }
        });
    }


}
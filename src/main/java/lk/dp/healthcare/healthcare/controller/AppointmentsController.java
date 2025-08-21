package lk.dp.healthcare.healthcare.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.util.Callback;

public class AppointmentsController {

    @FXML private TableView<Appointment> tblAppointments;

    @FXML private void handleNewAppoiment(){
        String appoimentId="1";
        String appoimentName="appoiment 1";
        String appoimentDate="2002.10.12";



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

    // Sample Appointment class - replace with your actual model
    public static class Appointment {
        private String id;
        private String patientName;
        private String doctor;
        private String dateTime;
        private String status;

        // Add constructor, getters and setters
    }
}
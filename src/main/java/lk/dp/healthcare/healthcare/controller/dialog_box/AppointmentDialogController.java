package lk.dp.healthcare.healthcare.controller.dialog_box;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import lk.dp.healthcare.healthcare.appoinment.AppointmentController;
import lk.dp.healthcare.healthcare.appoinment.ConcreteSchedulerMediator;
import lk.dp.healthcare.healthcare.appoinment.SchedulerMediator;
import lk.dp.healthcare.healthcare.model.Appointment;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class AppointmentDialogController {

    @FXML private ComboBox<String> cmbPatients;
    @FXML private ComboBox<String> cmbDoctors;
    @FXML private DatePicker dpAppointmentDate;
    @FXML private ComboBox<String> cmbTimeSlots;
    @FXML private ComboBox<String> cmbAppointmentType;
    @FXML private TextArea txtReason;
    @FXML private ComboBox<String> cmbStatus;

    private Stage dialogStage;
    private boolean saveClicked = false;

    @FXML
    public void initialize() {
        loadPatients();
        loadDoctors();
        loadTimeSlots();
        setDefaultValues();
    }

    public void setDialogStage(Stage dialogStage) {
        this.dialogStage = dialogStage;
    }

    public boolean isSaveClicked() {
        return saveClicked;
    }

    public Appointment getAppointmentData() {
        Appointment appointment = new Appointment();
        appointment.setPatientEmail(cmbPatients.getValue());
        appointment.setDoctorEmail(cmbDoctors.getValue());
        appointment.setAppointmentDate(dpAppointmentDate.getValue());
        appointment.setAppointmentTime(LocalTime.parse(cmbTimeSlots.getValue()));
        appointment.setAppointmentType(cmbAppointmentType.getValue());
        appointment.setReason(txtReason.getText());
        appointment.setStatus(cmbStatus.getValue());
        return appointment;
    }

    private void loadPatients() {
        // TODO: Load actual patients from database
        cmbPatients.getItems().addAll(
                "John Doe (P001)",
                "Jane Smith (P002)",
                "Mike Johnson (P003)",
                "Sarah Wilson (P004)",
                "David Brown (P005)"
        );
    }

    private void loadDoctors() {
        // TODO: Load actual doctors from database
        cmbDoctors.getItems().addAll(
                "Dr. Smith (Cardiology)",
                "Dr. Johnson (Neurology)",
                "Dr. Williams (Pediatrics)",
                "Dr. Brown (Orthopedics)",
                "Dr. Davis (General)"
        );
    }

    private void loadTimeSlots() {
        // Generate time slots from 8 AM to 5 PM in 30-minute intervals
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
        for (int hour = 8; hour <= 17; hour++) {
            for (int minute = 0; minute < 60; minute += 30) {
                String time = String.format("%02d:%02d", hour, minute);
                cmbTimeSlots.getItems().add(time);
            }
        }
    }

    private void setDefaultValues() {
        dpAppointmentDate.setValue(LocalDate.now());
        cmbStatus.getSelectionModel().selectFirst();
        cmbAppointmentType.getSelectionModel().selectFirst();
    }

    private boolean validateInput() {
        String errorMessage = "";

        if (cmbPatients.getValue() == null) {
            errorMessage += "Please select a patient!\n";
        }
        if (cmbDoctors.getValue() == null) {
            errorMessage += "Please select a doctor!\n";
        }
        if (dpAppointmentDate.getValue() == null) {
            errorMessage += "Please select a date!\n";
        }
        if (cmbTimeSlots.getValue() == null) {
            errorMessage += "Please select a time!\n";
        }
        if (cmbAppointmentType.getValue() == null) {
            errorMessage += "Please select appointment type!\n";
        }
        if (txtReason.getText() == null || txtReason.getText().trim().isEmpty()) {
            errorMessage += "Please enter reason for visit!\n";
        }

        if (errorMessage.isEmpty()) {
            return true;
        } else {
            showAlert("Validation Error", errorMessage);
            return false;
        }
    }

    @FXML
    private void handleSave() {
        if (validateInput()) {
            SchedulerMediator appointmentScheduleMediator = new ConcreteSchedulerMediator();
            AppointmentController controller = new AppointmentController(appointmentScheduleMediator);

            // Get values from UI
            String patientName = cmbPatients.getValue();
            String doctorName = cmbDoctors.getValue();
            LocalDate date = dpAppointmentDate.getValue();
            LocalTime time = LocalTime.parse(cmbTimeSlots.getValue(), DateTimeFormatter.ofPattern("HH:mm"));

            // Combine date + time into a single string (if AppointmentController expects String)
            String dateTime = date.toString() + " " + time.toString();

            System.out.println(dateTime + " " + time + " "+date);

            // Call mediator through controller
            controller.createAppointment(patientName, doctorName, date,time);

            saveClicked = true;
            dialogStage.close();
        }
    }


    @FXML
    private void handleCancel() {
        dialogStage.close();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
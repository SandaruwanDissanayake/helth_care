package lk.dp.healthcare.healthcare.controller.dialog_box;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import lk.dp.healthcare.healthcare.model.Doctor;

public class AddDoctorDialogController {

    @FXML private TextField txtDoctorId;
    @FXML private TextField txtFullName;
    @FXML private ComboBox<String> cmbSpecialization;
    @FXML private TextField txtContact;
    @FXML private TextField txtEmail;
    @FXML private TextArea txtQualifications;
    @FXML private TextField txtExperience;
    @FXML private ComboBox<String> cmbAvailability;
    @FXML private TextField txtConsultationFee;
    @FXML private ComboBox<String> cmbStatus;

    private Stage dialogStage;
    private boolean saveClicked = false;
    private Doctor doctor;

    @FXML
    public void initialize() {
        setDefaultValues();
    }

    public void setDialogStage(Stage dialogStage) {
        this.dialogStage = dialogStage;
    }

    public boolean isSaveClicked() {
        return saveClicked;
    }

    public Doctor getDoctorData() {
        return doctor;
    }

    private void setDefaultValues() {
        cmbStatus.getSelectionModel().selectFirst();
        cmbAvailability.getSelectionModel().selectFirst();
        txtConsultationFee.setText("0.00");
        txtExperience.setText("0");
    }

    private boolean validateInput() {
        String errorMessage = "";

        if (txtDoctorId.getText() == null || txtDoctorId.getText().trim().isEmpty()) {
            errorMessage += "Doctor ID is required!\n";
        }
        if (txtFullName.getText() == null || txtFullName.getText().trim().isEmpty()) {
            errorMessage += "Full name is required!\n";
        }
        if (cmbSpecialization.getValue() == null) {
            errorMessage += "Specialization is required!\n";
        }
        if (txtContact.getText() == null || txtContact.getText().trim().isEmpty()) {
            errorMessage += "Contact number is required!\n";
        }
        if (txtEmail.getText() == null || txtEmail.getText().trim().isEmpty()) {
            errorMessage += "Email is required!\n";
        } else if (!isValidEmail(txtEmail.getText())) {
            errorMessage += "Please enter a valid email address!\n";
        }
        if (txtQualifications.getText() == null || txtQualifications.getText().trim().isEmpty()) {
            errorMessage += "Qualifications are required!\n";
        }
        if (txtExperience.getText() == null || txtExperience.getText().trim().isEmpty()) {
            errorMessage += "Experience is required!\n";
        } else {
            try {
                int exp = Integer.parseInt(txtExperience.getText());
                if (exp < 0) {
                    errorMessage += "Experience cannot be negative!\n";
                }
            } catch (NumberFormatException e) {
                errorMessage += "Experience must be a number!\n";
            }
        }
        if (cmbAvailability.getValue() == null) {
            errorMessage += "Availability is required!\n";
        }
        if (txtConsultationFee.getText() == null || txtConsultationFee.getText().trim().isEmpty()) {
            errorMessage += "Consultation fee is required!\n";
        } else {
            try {
                double fee = Double.parseDouble(txtConsultationFee.getText());
                if (fee < 0) {
                    errorMessage += "Consultation fee cannot be negative!\n";
                }
            } catch (NumberFormatException e) {
                errorMessage += "Consultation fee must be a number!\n";
            }
        }
        if (cmbStatus.getValue() == null) {
            errorMessage += "Status is required!\n";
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
    private void handleSave() {
        if (validateInput()) {
            doctor = new Doctor();
            doctor.setDoctorId(txtDoctorId.getText().trim());
            doctor.setFullName(txtFullName.getText().trim());
            doctor.setSpecialization(cmbSpecialization.getValue());
            doctor.setContact(txtContact.getText().trim());
            doctor.setEmail(txtEmail.getText().trim());
            doctor.setQualifications(txtQualifications.getText().trim());
            doctor.setExperience(Integer.parseInt(txtExperience.getText().trim()));
            doctor.setAvailability(cmbAvailability.getValue());
            doctor.setConsultationFee(Double.parseDouble(txtConsultationFee.getText().trim()));
            doctor.setStatus(cmbStatus.getValue());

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
package lk.dp.healthcare.healthcare.controller.dialog_box;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import lk.dp.healthcare.healthcare.model.Patient;

import java.time.LocalDate;
import java.time.Period;

public class AddPatientDialogController {

    @FXML private TextField txtPatientId;
    @FXML private TextField txtFullName;
    @FXML private TextField txtNic;
    @FXML private DatePicker dpDob;
    @FXML private TextField txtAge;
    @FXML private ComboBox<String> cmbGender;
    @FXML private TextField txtPhone;
    @FXML private TextField txtEmail;
    @FXML private TextArea txtAddress;
    @FXML private TextField txtEmergencyName;
    @FXML private TextField txtEmergencyPhone;
    @FXML private ComboBox<String> cmbRelationship;
    @FXML private ComboBox<String> cmbBloodGroup;
    @FXML private TextArea txtAllergies;
    @FXML private TextArea txtMedicalHistory;
    @FXML private ComboBox<String> cmbStatus;

    private Stage dialogStage;
    private boolean saveClicked = false;
    private Patient patient;

    @FXML
    public void initialize() {
        setDefaultValues();
        setupDateListener();
    }

    public void setDialogStage(Stage dialogStage) {
        this.dialogStage = dialogStage;
    }

    public boolean isSaveClicked() {
        return saveClicked;
    }

    public Patient getPatientData() {
        return patient;
    }

    private void setDefaultValues() {
        cmbGender.getSelectionModel().selectFirst();
        cmbRelationship.getSelectionModel().selectFirst();
        cmbBloodGroup.getSelectionModel().select("Unknown");
        cmbStatus.getSelectionModel().select("New");
        dpDob.setValue(LocalDate.now().minusYears(30));
    }

    private void setupDateListener() {
        dpDob.valueProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                calculateAge(newValue);
            }
        });
    }

    private void calculateAge(LocalDate dob) {
        Period period = Period.between(dob, LocalDate.now());
        txtAge.setText(period.getYears() + " years");
    }

    private boolean validateInput() {
        String errorMessage = "";

        if (txtPatientId.getText() == null || txtPatientId.getText().trim().isEmpty()) {
            errorMessage += "Patient ID is required!\n";
        }
        if (txtFullName.getText() == null || txtFullName.getText().trim().isEmpty()) {
            errorMessage += "Full name is required!\n";
        }
        if (txtNic.getText() == null || txtNic.getText().trim().isEmpty()) {
            errorMessage += "NIC number is required!\n";
        }
        if (dpDob.getValue() == null) {
            errorMessage += "Date of birth is required!\n";
        } else if (dpDob.getValue().isAfter(LocalDate.now())) {
            errorMessage += "Date of birth cannot be in the future!\n";
        }
        if (cmbGender.getValue() == null) {
            errorMessage += "Gender is required!\n";
        }
        if (txtPhone.getText() == null || txtPhone.getText().trim().isEmpty()) {
            errorMessage += "Phone number is required!\n";
        } else if (!isValidPhone(txtPhone.getText())) {
            errorMessage += "Please enter a valid phone number!\n";
        }
        if (txtEmail.getText() == null || txtEmail.getText().trim().isEmpty()) {
            errorMessage += "Email is required!\n";
        } else if (!isValidEmail(txtEmail.getText())) {
            errorMessage += "Please enter a valid email address!\n";
        }
        if (txtAddress.getText() == null || txtAddress.getText().trim().isEmpty()) {
            errorMessage += "Address is required!\n";
        }
        if (txtEmergencyName.getText() == null || txtEmergencyName.getText().trim().isEmpty()) {
            errorMessage += "Emergency contact name is required!\n";
        }
        if (txtEmergencyPhone.getText() == null || txtEmergencyPhone.getText().trim().isEmpty()) {
            errorMessage += "Emergency phone number is required!\n";
        } else if (!isValidPhone(txtEmergencyPhone.getText())) {
            errorMessage += "Please enter a valid emergency phone number!\n";
        }
        if (cmbRelationship.getValue() == null) {
            errorMessage += "Relationship is required!\n";
        }
        if (cmbBloodGroup.getValue() == null) {
            errorMessage += "Blood group is required!\n";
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

    private boolean isValidPhone(String phone) {
        String phoneRegex = "^07[0-9]{8}$";
        return phone.matches(phoneRegex);
    }

    @FXML
    private void handleSave() {
        if (validateInput()) {
            patient = new Patient();
            patient.setPatientId(txtPatientId.getText().trim());
            patient.setFullName(txtFullName.getText().trim());
            patient.setNic(txtNic.getText().trim());
            patient.setDob(dpDob.getValue());
            patient.setAge(Period.between(dpDob.getValue(), LocalDate.now()).getYears());
            patient.setGender(cmbGender.getValue());
            patient.setPhone(txtPhone.getText().trim());
            patient.setEmail(txtEmail.getText().trim());
            patient.setAddress(txtAddress.getText().trim());
            patient.setEmergencyContactName(txtEmergencyName.getText().trim());
            patient.setEmergencyContactPhone(txtEmergencyPhone.getText().trim());
            patient.setEmergencyRelationship(cmbRelationship.getValue());
            patient.setBloodGroup(cmbBloodGroup.getValue());
            patient.setAllergies(txtAllergies.getText().trim());
            patient.setMedicalHistory(txtMedicalHistory.getText().trim());
            patient.setStatus(cmbStatus.getValue());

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
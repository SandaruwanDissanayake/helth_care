package lk.dp.healthcare.healthcare.controller.dialog_box;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import lk.dp.healthcare.healthcare.biling.*;
import lk.dp.healthcare.healthcare.dao.BillingDAO;


import java.io.IOException;
import java.time.LocalDate;
import java.util.Optional;

public class AddBillingDialogController {

    @FXML private ComboBox<String> cmbBillingType;
    @FXML private TextField txtAmount;
    @FXML private TextField txtPatientName;
    @FXML private TextField txtServiceType;
    @FXML private TextField txtDoctorName;
    @FXML private ComboBox<String> cmbConsultationType;
    @FXML private DatePicker dpBillDate;
    @FXML private TextField txtInsuranceProvider;
    @FXML private TextField txtPolicyNumber;
    @FXML private TextField txtCoverageAmount;
    @FXML private ComboBox<String> cmbPaymentStatus;
    @FXML private TextArea txtNotes;
    @FXML private GridPane gridInsurance;

    private BillingSystem billingSystem;
    private boolean saveClicked = false;

    @FXML
    private void initialize() {
        // Set current date as default
        dpBillDate.setValue(LocalDate.now());

        // Set default values
        cmbBillingType.setValue("Direct Payment");
        cmbConsultationType.setValue("General Consultation");
        cmbPaymentStatus.setValue("Pending");

        // Add listener for billing type changes
        cmbBillingType.valueProperty().addListener((obs, oldVal, newVal) -> {
            boolean isInsurance = "Insurance".equals(newVal);
            gridInsurance.setVisible(isInsurance);
            gridInsurance.setManaged(isInsurance);

            // Update payment status based on billing type
            if (isInsurance) {
                cmbPaymentStatus.setValue("Insurance Claim");
            } else {
                cmbPaymentStatus.setValue("Pending");
            }
        });
    }

    @FXML
    private void handleSave() {
        if (isInputValid()) {
            try {
                double amount = Double.parseDouble(txtAmount.getText().trim());
                String patientName = txtPatientName.getText().trim();
                String serviceType = txtServiceType.getText().trim();
                String doctorName = txtDoctorName.getText().trim();
                String consultationType = cmbConsultationType.getValue();
                String billDate = dpBillDate.getValue().toString();
                String paymentStatus = cmbPaymentStatus.getValue();
                String notes = txtNotes.getText().trim();

                System.out.println(amount);
                System.out.println(patientName);
                System.out.println(serviceType);
                System.out.println(doctorName);
                System.out.println(consultationType);
                System.out.println(billDate);
                System.out.println(paymentStatus);
                System.out.println(notes);

                Billing billing;
                if ("Insurance".equals(cmbBillingType.getValue())) {
                    String provider = txtInsuranceProvider.getText().trim();
                    String policyNumber = txtPolicyNumber.getText().trim();
                    double coverageAmount = txtCoverageAmount.getText().isEmpty() ? 0 :
                            Double.parseDouble(txtCoverageAmount.getText().trim());

                    billing = new InsuranceBilling(provider, policyNumber, coverageAmount);
                } else {
                    billing = new DirectBilling();
                }

                billingSystem = new ConsultationBillingSystem(
                        billing, doctorName, consultationType, billDate
                );

                // Set additional properties
//                billingSystem.setPatientName(patientName);
//                billingSystem.setServiceType(serviceType);
//                billingSystem.setAmount(amount);
//                billingSystem.setPaymentStatus(paymentStatus);
//                billingSystem.setNotes(notes);

                billingSystem.generateBill(amount,patientName,serviceType);

                BillingDAO dao=new BillingDAO();
                dao.saveConsultationBill((ConsultationBillingSystem) billingSystem,amount,patientName,serviceType);

                saveClicked = true;
                closeDialog();

            } catch (NumberFormatException e) {
                showAlert("Invalid Input", "Please enter valid numeric values for amount fields.");
            } catch (Exception e) {
                showAlert("Error", "Failed to create billing record: " + e.getMessage());
            }
        }
    }

    @FXML
    private void handleCancel() {
        saveClicked = false;
        closeDialog();
    }

    private boolean isInputValid() {
        String errorMessage = "";

        if (txtAmount.getText() == null || txtAmount.getText().trim().isEmpty()) {
            errorMessage += "Amount is required!\n";
        } else {
            try {
                Double.parseDouble(txtAmount.getText().trim());
            } catch (NumberFormatException e) {
                errorMessage += "Amount must be a valid number!\n";
            }
        }

        if (txtPatientName.getText() == null || txtPatientName.getText().trim().isEmpty()) {
            errorMessage += "Patient name is required!\n";
        }

        if (txtServiceType.getText() == null || txtServiceType.getText().trim().isEmpty()) {
            errorMessage += "Service type is required!\n";
        }

        if (txtDoctorName.getText() == null || txtDoctorName.getText().trim().isEmpty()) {
            errorMessage += "Doctor name is required!\n";
        }

        if ("Insurance".equals(cmbBillingType.getValue())) {
            if (txtInsuranceProvider.getText() == null || txtInsuranceProvider.getText().trim().isEmpty()) {
                errorMessage += "Insurance provider is required for insurance billing!\n";
            }
            if (txtPolicyNumber.getText() == null || txtPolicyNumber.getText().trim().isEmpty()) {
                errorMessage += "Policy number is required for insurance billing!\n";
            }
            if (!txtCoverageAmount.getText().isEmpty()) {
                try {
                    Double.parseDouble(txtCoverageAmount.getText().trim());
                } catch (NumberFormatException e) {
                    errorMessage += "Coverage amount must be a valid number!\n";
                }
            }
        }

        if (errorMessage.isEmpty()) {
            return true;
        } else {
            showAlert("Validation Error", errorMessage);
            return false;
        }
    }

    private void closeDialog() {
        Stage stage = (Stage) txtAmount.getScene().getWindow();
        stage.close();
    }


    public BillingSystem getBillingSystem() {
        return billingSystem;
    }

    public boolean isSaveClicked() {
        return saveClicked;
    }

    private static void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
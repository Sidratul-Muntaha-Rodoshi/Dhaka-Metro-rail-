package com.example.dhakametrorailoperations;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class ReleaseRecoveredPropertyController {
    @FXML
    private ComboBox<String> handoverStatusComboBox;

    @FXML
    private DatePicker collectionDateDatePicker;

    @FXML
    private TextField claimReferenceNumTextField;

    @FXML
    private Button releasePropertyButton;

    @FXML
    private ComboBox<String> OwnerVerificationComboBox;

    @FXML
    private TextField verificationDocumentNumTextField;

    // Initialize ComboBoxes
    @FXML
    public void initialize() {

        handoverStatusComboBox.getItems().addAll(
                "Ready for Collection",
                "Collected",
                "Pending"
        );

        OwnerVerificationComboBox.getItems().addAll(
                "Verified",
                "Not Verified",
                "Pending Verification"
        );
    }

    // Release Property Button
    @FXML
    public void handleReleasePropertyButton() {

        String claimReference = claimReferenceNumTextField.getText().trim();
        String documentNumber = verificationDocumentNumTextField.getText().trim();
        String handoverStatus = handoverStatusComboBox.getValue();
        String verificationStatus = OwnerVerificationComboBox.getValue();

        if (claimReference.isEmpty() ||
                documentNumber.isEmpty() ||
                handoverStatus == null ||
                verificationStatus == null ||
                collectionDateDatePicker.getValue() == null) {

            showAlert(Alert.AlertType.WARNING,
                    "Missing Information",
                    "Please fill in all required information.");
            return;
        }

        if (!verificationStatus.equals("Verified")) {
            showAlert(Alert.AlertType.WARNING,
                    "Verification Required",
                    "Owner verification must be completed before releasing property.");
            return;
        }

        if (!handoverStatus.equals("Ready for Collection")) {
            showAlert(Alert.AlertType.WARNING,
                    "Invalid Handover Status",
                    "Property must be Ready for Collection.");
            return;
        }

        showAlert(Alert.AlertType.INFORMATION,
                "Property Release Recorded",
                "Claim Reference: " + claimReference +
                        "\nDocument Number: " + documentNumber +
                        "\nVerification: " + verificationStatus +
                        "\nHandover Status: " + handoverStatus +
                        "\nCollection Date: " + collectionDateDatePicker.getValue() +
                        "\nProperty release record submitted successfully.");
    }

    private void showAlert(Alert.AlertType type,
                           String title,
                           String message) {

        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}

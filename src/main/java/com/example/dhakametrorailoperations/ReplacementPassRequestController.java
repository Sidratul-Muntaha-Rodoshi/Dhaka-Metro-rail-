package com.example.dhakametrorailoperations;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

public class ReplacementPassRequestController {
    @FXML
    private Button submitRequestButton;

    @FXML
    private TextField contactNumTerxtField;

    @FXML
    private TextField existingNumTextField;

    @FXML
    private ComboBox<String> replacementRequestComboBox;

    // Initialize ComboBox
    @FXML
    public void initialize() {

        replacementRequestComboBox.getItems().addAll(
                "Lost Pass",
                "Damaged Pass",
                "Expired Pass",
                "Faulty Pass"
        );
    }

    // Submit Replacement Request
    @FXML
    public void handleSubmitRequest() {

        String contactNumber = contactNumTerxtField.getText().trim();
        String passNumber = existingNumTextField.getText().trim();
        String requestType = replacementRequestComboBox.getValue();

        if (contactNumber.isEmpty() ||
                passNumber.isEmpty() ||
                requestType == null) {

            showAlert(Alert.AlertType.WARNING,
                    "Missing Information",
                    "Please fill in all required information.");
            return;
        }

        showAlert(Alert.AlertType.INFORMATION,
                "Replacement Request Submitted",
                "Contact Number: " + contactNumber +
                        "\nExisting Pass Number: " + passNumber +
                        "\nReplacement Reason: " + requestType +
                        "\nYour replacement pass request has been submitted successfully.");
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

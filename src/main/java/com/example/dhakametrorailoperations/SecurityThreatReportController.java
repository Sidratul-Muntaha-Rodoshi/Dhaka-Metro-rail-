package com.example.dhakametrorailoperations;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;

public class SecurityThreatReportController {
    @FXML
    private TextArea threatDescriptionTextArea;

    @FXML
    private ComboBox<String> threatTypeComboBox;

    @FXML
    private Button submitReportButton;

    // Initialize ComboBox
    @FXML
    public void initialize() {

        threatTypeComboBox.getItems().addAll(
                "Suspicious Activity",
                "Unauthorized Access",
                "Security Breach",
                "Threatening Behavior",
                "Safety Concern",
                "Other"
        );
    }

    // Submit Report Button
    @FXML
    public void handlrSubmitReportButton() {

        String description = threatDescriptionTextArea.getText().trim();
        String threatType = threatTypeComboBox.getValue();

        if (description.isEmpty() || threatType == null) {

            showAlert(Alert.AlertType.WARNING,
                    "Missing Information",
                    "Please select a threat type and enter the description.");
            return;
        }

        showAlert(Alert.AlertType.INFORMATION,
                "Threat Report Submitted",
                "Threat Type: " + threatType +
                        "\nDescription: " + description +
                        "\nSecurity threat report submitted successfully to OCC.");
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

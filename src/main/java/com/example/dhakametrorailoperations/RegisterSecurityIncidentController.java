package com.example.dhakametrorailoperations;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class RegisterSecurityIncidentController {
    @FXML
    private TextField incidentLocationTextField;

    @FXML
    private TextArea incidentDescriptionTextArea;

    @FXML
    private TextField incidentIDTextField;

    @FXML
    private ComboBox<String> incidentCatagoryComboBox;

    @FXML
    private Button registerIncidentButton;

    @FXML
    private DatePicker incidentDateDatePicker;

    // Initialize ComboBox
    @FXML
    public void initialize() {

        incidentCatagoryComboBox.getItems().addAll(
                "Theft",
                "Harassment",
                "Suspicious Activity",
                "Physical Altercation",
                "Property Damage",
                "Other"
        );
    }

    // Register Incident Button
    @FXML
    public void handleRegisterIncidentButton() {

        String incidentID = incidentIDTextField.getText().trim();
        String location = incidentLocationTextField.getText().trim();
        String description = incidentDescriptionTextArea.getText().trim();
        String category = incidentCatagoryComboBox.getValue();

        if (incidentID.isEmpty() ||
                location.isEmpty() ||
                description.isEmpty() ||
                category == null ||
                incidentDateDatePicker.getValue() == null) {

            showAlert(Alert.AlertType.WARNING,
                    "Missing Information",
                    "Please fill in all required information.");
            return;
        }

        showAlert(Alert.AlertType.INFORMATION,
                "Incident Registered",
                "Incident ID: " + incidentID +
                        "\nLocation: " + location +
                        "\nCategory: " + category +
                        "\nDate: " + incidentDateDatePicker.getValue() +
                        "\nDescription: " + description +
                        "\nIncident registered successfully.");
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

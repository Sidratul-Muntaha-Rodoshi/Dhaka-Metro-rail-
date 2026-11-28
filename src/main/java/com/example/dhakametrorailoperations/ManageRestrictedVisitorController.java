package com.example.dhakametrorailoperations;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class ManageRestrictedVisitorController {
    @FXML
    private TextField visitorOrganizationTextField;

    @FXML
    private DatePicker visitDateDatePicker;

    @FXML
    private ComboBox<String> visitPurposeComboBox;

    @FXML
    private Button registerVisitorButton;

    @FXML
    private ComboBox<String> authorizeZoneComboBox;

    @FXML
    private TextField visitorPassIDTextField;

    // Initialization
    @FXML
    public void initialize() {

        visitPurposeComboBox.getItems().addAll(
                "Maintenance",
                "Inspection",
                "Official Meeting",
                "Emergency Work",
                "Other"
        );

        authorizeZoneComboBox.getItems().addAll(
                "Platform Area",
                "Control Room",
                "Technical Room",
                "Staff Only Area"
        );
    }

    // Register Visitor Button
    @FXML
    public void handleRegisterVAisitorButton() {

        String organization = visitorOrganizationTextField.getText();
        String visitorPassID = visitorPassIDTextField.getText();
        String purpose = visitPurposeComboBox.getValue();
        String zone = authorizeZoneComboBox.getValue();

        if (organization.isEmpty() ||
                visitorPassID.isEmpty() ||
                purpose == null ||
                zone == null ||
                visitDateDatePicker.getValue() == null) {

            showAlert(
                    Alert.AlertType.WARNING,
                    "Missing Information",
                    "Please fill in all required information."
            );
            return;
        }

        showAlert(
                Alert.AlertType.INFORMATION,
                "Visitor Registered Successfully",
                "Organization: " + organization +
                        "\nVisitor Pass ID: " + visitorPassID +
                        "\nVisit Purpose: " + purpose +
                        "\nAuthorized Zone: " + zone +
                        "\nVisit Date: " + visitDateDatePicker.getValue()
        );
    }

    // Alert Method
    private void showAlert(Alert.AlertType type, String title, String message) {

        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}

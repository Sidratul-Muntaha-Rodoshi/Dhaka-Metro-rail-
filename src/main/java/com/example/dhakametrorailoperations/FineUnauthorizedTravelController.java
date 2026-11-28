package com.example.dhakametrorailoperations;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class FineUnauthorizedTravelController {
    @FXML
    private TextField fineAmountTextField;

    @FXML
    private ComboBox<String> validationTypeComboBox;

    @FXML
    private TextField violationIDTextField;

    @FXML
    private DatePicker fineDateDatePicker;

    @FXML
    private Button issueFineButton;

    // Initialization
    @FXML
    public void initialize() {

        validationTypeComboBox.getItems().addAll(
                "Invalid Ticket",
                "No Valid Ticket",
                "Expired MRT Pass",
                "Unauthorized Entry"
        );
    }

    // Issue Fine Button
    @FXML
    public void handleIssueFineButton() {

        String fineAmount = fineAmountTextField.getText();
        String validationType = validationTypeComboBox.getValue();
        String violationID = violationIDTextField.getText();

        if (fineAmount.isEmpty() ||
                validationType == null ||
                violationID.isEmpty() ||
                fineDateDatePicker.getValue() == null) {

            showAlert(
                    Alert.AlertType.WARNING,
                    "Missing Information",
                    "Please fill in all required information."
            );
            return;
        }

        try {
            double amount = Double.parseDouble(fineAmount);

            if (amount <= 0) {
                showAlert(
                        Alert.AlertType.WARNING,
                        "Invalid Fine Amount",
                        "Fine amount must be greater than zero."
                );
                return;
            }

            showAlert(
                    Alert.AlertType.INFORMATION,
                    "Fine Issued Successfully",
                    "Violation ID: " + violationID +
                            "\nViolation Type: " + validationType +
                            "\nFine Amount: " + amount +
                            "\nFine Date: " + fineDateDatePicker.getValue()
            );

        } catch (NumberFormatException e) {
            showAlert(
                    Alert.AlertType.ERROR,
                    "Invalid Amount",
                    "Please enter a valid numeric fine amount."
            );
        }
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

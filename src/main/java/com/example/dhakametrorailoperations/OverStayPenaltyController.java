package com.example.dhakametrorailoperations;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import javafx.event.ActionEvent;

public class OverStayPenaltyController {
    @FXML
    private TextField ticketNumberTextField;

    @FXML
    private TextField entryTimeTextField;

    @FXML
    private TextField exitTimeTextField;

    @FXML
    private Button calculatePenaltyButton;

    @FXML
    private TextField extraTimeTextField;

    // Demo rate: 5 Taka per extra minute
    private final double penaltyRate = 5.0;

    // Initialization
    @FXML
    public void initialize() {

    }

    // Calculate Penalty Button
    @FXML
    public void handleCalculatePenalty(ActionEvent actionEvent) {

        String ticketNumber = ticketNumberTextField.getText();
        String entryTime = entryTimeTextField.getText();
        String exitTime = exitTimeTextField.getText();
        String extraTime = extraTimeTextField.getText();

        if (ticketNumber.isEmpty() ||
                entryTime.isEmpty() ||
                exitTime.isEmpty() ||
                extraTime.isEmpty()) {

            showAlert(
                    Alert.AlertType.WARNING,
                    "Missing Information",
                    "Please fill in all required information."
            );
            return;
        }

        try {

            double minutes = Double.parseDouble(extraTime);

            if (minutes < 0) {
                showAlert(
                        Alert.AlertType.WARNING,
                        "Invalid Extra Time",
                        "Extra time cannot be negative."
                );
                return;
            }

            double penaltyAmount = minutes * penaltyRate;

            showAlert(
                    Alert.AlertType.INFORMATION,
                    "Penalty Calculated Successfully",
                    "Ticket Number: " + ticketNumber +
                            "\nEntry Time: " + entryTime +
                            "\nExit Time: " + exitTime +
                            "\nExtra Time: " + minutes + " minutes" +
                            "\nPenalty Amount: " + penaltyAmount + " Taka"
            );

        } catch (NumberFormatException e) {

            showAlert(
                    Alert.AlertType.ERROR,
                    "Invalid Extra Time",
                    "Please enter extra time in numbers."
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

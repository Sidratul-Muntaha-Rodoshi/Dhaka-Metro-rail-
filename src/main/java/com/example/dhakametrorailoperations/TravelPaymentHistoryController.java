package com.example.dhakametrorailoperations;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;

import javafx.event.ActionEvent;

public class TravelPaymentHistoryController
{
    @FXML
    private DatePicker endDateDatePicker;

    @FXML
    private ComboBox<String> historyTypeComboBox;

    @FXML
    private ComboBox<String> transcationStatusComboBox;

    @FXML
    private Button searchHistoryButton;

    @FXML
    private DatePicker startDateDatePicker;

    // Initialize ComboBoxes
    @FXML
    public void initialize() {

        historyTypeComboBox.getItems().addAll(
                "Travel History",
                "Payment History",
                "All History"
        );

        transcationStatusComboBox.getItems().addAll(
                "Successful",
                "Pending",
                "Failed",
                "All Status"
        );
    }

    // Search History Button
    @FXML
    public void handleHistoryButton() {

        String historyType = historyTypeComboBox.getValue();
        String status = transcationStatusComboBox.getValue();

        if (startDateDatePicker.getValue() == null ||
                endDateDatePicker.getValue() == null ||
                historyType == null ||
                status == null) {

            showAlert(Alert.AlertType.WARNING,
                    "Missing Information",
                    "Please select all search information.");
            return;
        }

        if (endDateDatePicker.getValue().isBefore(startDateDatePicker.getValue())) {

            showAlert(Alert.AlertType.WARNING,
                    "Invalid Date Range",
                    "End date cannot be before start date.");
            return;
        }

        showAlert(Alert.AlertType.INFORMATION,
                "History Search Completed",
                "History Type: " + historyType +
                        "\nTransaction Status: " + status +
                        "\nStart Date: " + startDateDatePicker.getValue() +
                        "\nEnd Date: " + endDateDatePicker.getValue() +
                        "\nHistory search completed successfully.");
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
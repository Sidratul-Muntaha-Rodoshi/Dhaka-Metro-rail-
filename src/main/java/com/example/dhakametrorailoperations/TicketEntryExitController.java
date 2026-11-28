package com.example.dhakametrorailoperations;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

public class TicketEntryExitController
{
    @FXML
    private Button submitButton;

    @FXML
    private TextField passengerIdTextField;

    @FXML
    private TextField ticketNumberTextField;

    @FXML
    private ComboBox<String> nameStationComboBox;

    @FXML
    private ComboBox<String> entryExitComboBox;

    // Initialize ComboBoxes
    @FXML
    public void initialize() {

        nameStationComboBox.getItems().addAll(
                "Uttara North",
                "Pallabi",
                "Agargaon",
                "Farmgate",
                "Shahbagh",
                "Motijheel"
        );

        entryExitComboBox.getItems().addAll(
                "Entry",
                "Exit"
        );
    }

    // Submit Button
    @FXML
    public void handleTicketEntryExit() {

        String passengerId = passengerIdTextField.getText().trim();
        String ticketNumber = ticketNumberTextField.getText().trim();
        String station = nameStationComboBox.getValue();
        String action = entryExitComboBox.getValue();

        if (passengerId.isEmpty() ||
                ticketNumber.isEmpty() ||
                station == null ||
                action == null) {

            showAlert(Alert.AlertType.WARNING,
                    "Missing Information",
                    "Please fill in all required information.");
            return;
        }

        showAlert(Alert.AlertType.INFORMATION,
                "Ticket Entry/Exit Recorded",
                "Passenger ID: " + passengerId +
                        "\nTicket Number: " + ticketNumber +
                        "\nStation: " + station +
                        "\nAction: " + action +
                        "\nTicket entry/exit record submitted successfully.");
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
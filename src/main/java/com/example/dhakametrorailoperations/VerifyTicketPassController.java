package com.example.dhakametrorailoperations;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

public class VerifyTicketPassController {
    @FXML
    private ComboBox<String> credentialTypeComboBox;

    @FXML
    private ComboBox<String> verificationStationComboBox;

    @FXML
    private ComboBox<String> verificationDateComboBox;

    @FXML
    private Button verifyButton;

    @FXML
    private TextField passNumTextField;

    // Initialize ComboBoxes
    @FXML
    public void initialize() {

        credentialTypeComboBox.getItems().addAll(
                "E-Ticket",
                "MRT Pass"
        );

        verificationStationComboBox.getItems().addAll(
                "Uttara North",
                "Pallabi",
                "Agargaon",
                "Farmgate",
                "Shahbagh",
                "Motijheel"
        );

        verificationDateComboBox.getItems().addAll(
                "Today",
                "Yesterday",
                "Other Date"
        );
    }

    // Verify Button
    @FXML
    public void handleaVerifyaButton() {

        String credentialType = credentialTypeComboBox.getValue();
        String station = verificationStationComboBox.getValue();
        String verificationDate = verificationDateComboBox.getValue();
        String passNumber = passNumTextField.getText().trim();

        if (credentialType == null ||
                station == null ||
                verificationDate == null ||
                passNumber.isEmpty()) {

            showAlert(Alert.AlertType.WARNING,
                    "Missing Information",
                    "Please fill in all required information.");
            return;
        }

        showAlert(Alert.AlertType.INFORMATION,
                "Verification Completed",
                "Credential Type: " + credentialType +
                        "\nTicket/Pass Number: " + passNumber +
                        "\nStation: " + station +
                        "\nVerification Date: " + verificationDate +
                        "\nVerification request processed successfully.");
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

package com.example.dhakametrorailoperations;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;

import java.awt.event.ActionEvent;

public class LockLostPassController {
    @FXML
    private ComboBox<String> lastUsedStationComboBox;

    @FXML
    private ComboBox<String> reasonForLockComboBox;

    @FXML
    private DatePicker lossDateDatePicker;

    @FXML
    private TextField mrtPassNumberTextField;

    @FXML
    private Button lockPassButton;

    // Initialization
    @FXML
    public void initialize() {

        lastUsedStationComboBox.getItems().addAll(
                "Uttara North",
                "Pallabi",
                "Agargaon",
                "Farmgate",
                "Shahbagh",
                "Motijheel"
        );

        reasonForLockComboBox.getItems().addAll(
                "Lost",
                "Stolen",
                "Damaged"
        );
    }

    // Lock Lost Pass Button
    @FXML
    public void handleLockLastPass() {

        String passNumber = mrtPassNumberTextField.getText();
        String station = lastUsedStationComboBox.getValue();
        String reason = reasonForLockComboBox.getValue();

        if (passNumber.isEmpty() ||
                station == null ||
                reason == null ||
                lossDateDatePicker.getValue() == null) {

            showAlert(
                    Alert.AlertType.WARNING,
                    "Missing Information",
                    "Please fill in all required information."
            );
            return;
        }

        showAlert(
                Alert.AlertType.INFORMATION,
                "Pass Lock Request Submitted",
                "MRT Pass Number: " + passNumber +
                        "\nLast Used Station: " + station +
                        "\nReason: " + reason +
                        "\nLoss Date: " + lossDateDatePicker.getValue() +
                        "\nYour pass lock request has been submitted successfully."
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

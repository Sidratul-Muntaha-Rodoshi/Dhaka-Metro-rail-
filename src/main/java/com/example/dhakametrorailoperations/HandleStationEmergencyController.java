package com.example.dhakametrorailoperations;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;

public class HandleStationEmergencyController {
    @FXML
    private ComboBox<String> affectedStationCombOBox;

    @FXML
    private ComboBox<String> emergencyTypeComboBox;

    @FXML
    private Button reportEmergencyButton;

    // Initialization
    @FXML
    public void initialize() {

        affectedStationCombOBox.getItems().addAll(
                "Uttara North",
                "Pallabi",
                "Agargaon",
                "Farmgate",
                "Shahbagh",
                "Motijheel"
        );

        emergencyTypeComboBox.getItems().addAll(
                "Medical Emergency",
                "Fire Emergency",
                "Technical Problem",
                "Security Emergency",
                "Other"
        );
    }

    // Report Emergency Button
    @FXML
    public void handleReportEmergencyButton() {

        String station = affectedStationCombOBox.getValue();
        String emergency = emergencyTypeComboBox.getValue();

        if (station == null || emergency == null) {

            showAlert(
                    Alert.AlertType.WARNING,
                    "Missing Information",
                    "Please select affected station and emergency type."
            );

            return;
        }

        showAlert(
                Alert.AlertType.INFORMATION,
                "Emergency Report Submitted",
                "Affected Station: " + station +
                        "\nEmergency Type: " + emergency +
                        "\nEmergency report submitted successfully."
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

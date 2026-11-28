package com.example.dhakametrorailoperations;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class ManageLostPropertyController {
    @FXML
    private ComboBox<String> foundStationComboBox;

    @FXML
    private Button savePropertyButton;

    @FXML
    private TextField propertyRecordIDTextField;

    @FXML
    private ComboBox<String> propertyCatagoryComboBox;

    @FXML
    private DatePicker foundDateDatePicker;

    @FXML
    private TextArea propertyDescriptionTextArea;

    // Initialization
    @FXML
    public void initialize() {

        foundStationComboBox.getItems().addAll(
                "Uttara North",
                "Pallabi",
                "Agargaon",
                "Farmgate",
                "Shahbagh",
                "Motijheel"
        );

        propertyCatagoryComboBox.getItems().addAll(
                "Mobile Phone",
                "Wallet",
                "Bag",
                "Documents",
                "Electronic Device",
                "Other"
        );
    }

    // Save Property Button
    @FXML
    public void handleSavePropertyButton() {

        String recordID = propertyRecordIDTextField.getText();
        String station = foundStationComboBox.getValue();
        String category = propertyCatagoryComboBox.getValue();
        String description = propertyDescriptionTextArea.getText();

        if (recordID.isEmpty() ||
                station == null ||
                category == null ||
                foundDateDatePicker.getValue() == null ||
                description.isEmpty()) {

            showAlert(
                    Alert.AlertType.WARNING,
                    "Missing Information",
                    "Please fill in all required information."
            );
            return;
        }

        showAlert(
                Alert.AlertType.INFORMATION,
                "Property Saved Successfully",
                "Property Record ID: " + recordID +
                        "\nFound Station: " + station +
                        "\nProperty Category: " + category +
                        "\nFound Date: " + foundDateDatePicker.getValue() +
                        "\nDescription: " + description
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

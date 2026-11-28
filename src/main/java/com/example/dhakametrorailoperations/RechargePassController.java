package com.example.dhakametrorailoperations;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

public class RechargePassController {

    @FXML
    private Button submitRequestButton;

    @FXML
    private TextField contactNumTerxtField;

    @FXML
    private TextField existingNumTextField;

    @FXML
    private ComboBox<String> replacementRequestComboBox;

    // Initialize
    @FXML
    public void initialize() {

        replacementRequestComboBox.getItems().addAll(
                "500 Taka",
                "1000 Taka",
                "1500 Taka",
                "2000 Taka"
        );
    }

    // Submit Recharge Request
    @FXML
    public void handleSubmitRequest() {

        String contactNumber = contactNumTerxtField.getText().trim();
        String passNumber = existingNumTextField.getText().trim();
        String amount = replacementRequestComboBox.getValue();

        if (contactNumber.isEmpty() ||
                passNumber.isEmpty() ||
                amount == null) {

            showAlert(Alert.AlertType.WARNING,
                    "Missing Information",
                    "Please fill in all required fields.");
            return;
        }

        showAlert(Alert.AlertType.INFORMATION,
                "Recharge Successful",
                "Contact Number: " + contactNumber +
                        "\nPass Number: " + passNumber +
                        "\nRecharge Amount: " + amount +
                        "\nRecharge request submitted successfully.");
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

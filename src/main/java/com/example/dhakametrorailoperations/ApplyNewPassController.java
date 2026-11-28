package com.example.dhakametrorailoperations;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

public class ApplyNewPassController {
    @FXML
    private Button applypassButton;

    @FXML
    private TextField occupationTextField;

    @FXML
    private TextField dateOfBirthTextField;

    @FXML
    private TextField nationalIdTextField;

    @FXML
    private ComboBox<String> passCatagoryComboBox;

    // Initialization
    @FXML
    public void initialize() {

        passCatagoryComboBox.getItems().addAll(
                "Regular",
                "Student",
                "Senior Citizen",
                "Special"
        );
    }

    // Apply New MRT Pass Button
    @FXML
    public void handleApplyPass() {

        String occupation = occupationTextField.getText();
        String dateOfBirth = dateOfBirthTextField.getText();
        String nationalId = nationalIdTextField.getText();
        String passCategory = passCatagoryComboBox.getValue();

        if (occupation.isEmpty() ||
                dateOfBirth.isEmpty() ||
                nationalId.isEmpty() ||
                passCategory == null) {

            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Missing Information");
            alert.setHeaderText(null);
            alert.setContentText("Please fill in all information.");
            alert.showAndWait();

            return;
        }

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Application Successful");
        alert.setHeaderText("MRT Pass Application Submitted");
        alert.setContentText(
                "Occupation: " + occupation +
                        "\nDate of Birth: " + dateOfBirth +
                        "\nPass Category: " + passCategory +
                        "\nYour application has been submitted successfully."
        );

        alert.showAndWait();
    }
}

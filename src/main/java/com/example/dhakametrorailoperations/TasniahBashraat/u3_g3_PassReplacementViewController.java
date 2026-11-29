package com.example.dhakametrorailoperations.TasniahBashraat;

import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import java.util.ArrayList;

public class u3_g3_PassReplacementViewController
{
    @javafx.fxml.FXML
    private TextField newPassIdTextField;
    @javafx.fxml.FXML
    private Label requestStatusLabel;
    @javafx.fxml.FXML
    private Label currentBalanceLabel;
    @javafx.fxml.FXML
    private Label passStatusLabel;
    @javafx.fxml.FXML
    private Label passengerNameLabel;
    @javafx.fxml.FXML
    private Label replacementReasonLabel;
    @javafx.fxml.FXML
    private TextField searchTextField;
    @javafx.fxml.FXML
    private TextArea remarksTextArea;
    @javafx.fxml.FXML
    private DatePicker replacementDatePicker;
    @javafx.fxml.FXML
    private Label requestNumberLabel;
    @javafx.fxml.FXML
    private Label oldPassIdLabel;
    private ArrayList<u3_g3_PassReplacement> passReplacementList;

    @javafx.fxml.FXML
    public void initialize() {

        passReplacementList = new ArrayList<>();
    }

    @javafx.fxml.FXML
    public void handleRejectReplacementButton() {
        if (searchTextField.getText().isEmpty()) {
            return;
        }
        if (newPassIdTextField.getText().isEmpty()) {
            return;
        }
        if (replacementDatePicker.getValue() == null) {
            return;
        }
        if (remarksTextArea.getText().isEmpty()) {
            return;
        }
        if (requestNumberLabel.getText().isEmpty()) {
            return;
        }
        if (oldPassIdLabel.getText().isEmpty()) {
            return;
        }
        if (!requestStatusLabel.getText().equals("Pending")) {
            return;
        }
        if (newPassIdTextField.getText().equals(oldPassIdLabel.getText())) {
            return;
        }
    }

    @javafx.fxml.FXML
    public void handleApproveReplacementButton() {
        if (searchTextField.getText().isEmpty()) {
            return;
        }
        if (newPassIdTextField.getText().isEmpty()) {
            return;
        }
        if (replacementDatePicker.getValue() == null) {
            return;
        }
        if (remarksTextArea.getText().isEmpty()) {
            return;
        }
        if (requestNumberLabel.getText().isEmpty()) {
            return;
        }
        if (oldPassIdLabel.getText().isEmpty()) {
            return;
        }
        if (!requestStatusLabel.getText().equals("Pending")) {
            return;
        }
        if (newPassIdTextField.getText().equals(oldPassIdLabel.getText())) {
            return;
        }
    }

    @javafx.fxml.FXML
    public void handleBackToDashboardButton()  {

    }

    @javafx.fxml.FXML
    public void handleSearchPassengerButton() {
        String passId = searchTextField.getText();
        if (passId.isEmpty()) {
            return;
        }
    }
}
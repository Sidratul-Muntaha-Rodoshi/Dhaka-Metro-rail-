package com.example.dhakametrorailoperations.TasniahBashraat;

import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import java.time.LocalDate;
import java.util.ArrayList;

public class u3_g2_PassActivationViewController
{
    @javafx.fxml.FXML
    private Label passCategoryLabel;
    @javafx.fxml.FXML
    private Label passIdLabel;
    @javafx.fxml.FXML
    private Label passengerNameLabel;
    @javafx.fxml.FXML
    private Label activationStatusLabel;
    @javafx.fxml.FXML
    private TextField searchTextField;
    @javafx.fxml.FXML
    private Label nidLabel;
    @javafx.fxml.FXML
    private Label registrationStatusLabel;
    @javafx.fxml.FXML
    private TextArea remarksTextArea;
    @javafx.fxml.FXML
    private Label phoneNumberLabel;
    @javafx.fxml.FXML
    private Label dobLabel;
    @javafx.fxml.FXML
    private DatePicker activationDatePicker;
    private ArrayList<u3_g2_PassActivation> passActivationList;

    public void initialize() {
        passActivationList = new ArrayList<>();
    }

    @javafx.fxml.FXML
    public void handleActivatePassButton() {

        if (searchTextField.getText().isEmpty()) {
            return;
        }
        if (!registrationStatusLabel.getText().equals("Approved")) {
            return;
        }
        if (activationDatePicker.getValue() == null) {
            return;
        }
        if (passIdLabel.getText().isEmpty()) {
            return;

        }

        String passId = passIdLabel.getText();
        LocalDate activationDate = activationDatePicker.getValue();
        String remarks = remarksTextArea.getText();

        u3_g2_PassActivation pa = new u3_g2_PassActivation(passId, activationDate,"Activated", remarks);
        passActivationList.add(pa);
        activationStatusLabel.setText("Activated");

    }

    @javafx.fxml.FXML
    public void handleBackToDashboardButton() {

    }

    @javafx.fxml.FXML
    public void handleSearchPassengerButton() {
        String passId = searchTextField.getText();

        if (passId.isEmpty()) {
            return;
        }
    }

    @javafx.fxml.FXML
    public void handleRejectActivationButton() {

        if (searchTextField.getText().isEmpty()) {
            return;
        }

        if (passIdLabel.getText().isEmpty()) {
            return;
        }

        if (activationDatePicker.getValue() == null) {
            return;
        }

        String passId = passIdLabel.getText();
        LocalDate activationDate = activationDatePicker.getValue();
        String remarks = remarksTextArea.getText();

        u3_g2_PassActivation pa = new u3_g2_PassActivation(passId, activationDate, "Rejected", remarks
        );
        passActivationList.add(pa);
        activationStatusLabel.setText("Rejected");
    }
}
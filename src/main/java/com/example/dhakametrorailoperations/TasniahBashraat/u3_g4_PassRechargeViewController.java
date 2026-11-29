package com.example.dhakametrorailoperations.TasniahBashraat;

import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import java.time.LocalDate;
import java.util.ArrayList;

public class u3_g4_PassRechargeViewController
{
    @javafx.fxml.FXML
    private Label passCategoryLabel;
    @javafx.fxml.FXML
    private TextField rechargeAmountTextField;
    @javafx.fxml.FXML
    private Label currentBalanceLabel;
    @javafx.fxml.FXML
    private Label passStatusLabel;
    @javafx.fxml.FXML
    private DatePicker rechargeDatePicker;
    @javafx.fxml.FXML
    private Label passIdLabel;
    @javafx.fxml.FXML
    private Label passengerNameLabel;
    @javafx.fxml.FXML
    private Label updatedBalanceLabel;
    @javafx.fxml.FXML
    private TextField searchTextField;
    @javafx.fxml.FXML
    private ComboBox<String> paymentTypeComboBox;
    private ArrayList<u3_g4_PassRecharge> passRechargeList;

    @javafx.fxml.FXML
    public void initialize() {
        paymentTypeComboBox.getItems().addAll("Bkash", "Nagad", "Rocket","Credit card","Debit Card");
        passRechargeList = new ArrayList<>();

    }

    @javafx.fxml.FXML
    public void handleProcessRechargeButton() {
        if (passIdLabel.getText().isEmpty()) {
            return;
        }
        if (updatedBalanceLabel.getText().isEmpty()) {
            return;
        }
        if (rechargeAmountTextField.getText().isEmpty()) {
            return;
        }

        if (paymentTypeComboBox.getValue() == null) {
            return;
        }
        if (rechargeDatePicker.getValue() == null) {
            return;
        }

        if (currentBalanceLabel.getText().isEmpty()) {
            return;
        }


    }

    @javafx.fxml.FXML
    public void handleValidateRechargeButton() {
        String passId = passIdLabel.getText();
        String paymentType = paymentTypeComboBox.getValue();
        LocalDate rechargeDate = rechargeDatePicker.getValue();

        if (rechargeAmountTextField.getText().isEmpty()) {
            return;
        }
        if (Float.parseFloat(rechargeAmountTextField.getText()) <= 0) {
            return;
        }
        if (paymentTypeComboBox.getValue() == null) {
            return;
        }
        if (passIdLabel.getText() == null ||
                passIdLabel.getText().isEmpty()) {
            return;
        }

        if (rechargeDatePicker.getValue() == null) {
            return;
        }

        Float rechargeAmount = Float.parseFloat(rechargeAmountTextField.getText());

        u3_g4_PassRecharge pr = new u3_g4_PassRecharge(passId, rechargeAmount, paymentType, rechargeDate);
        passRechargeList.add(pr);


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
}
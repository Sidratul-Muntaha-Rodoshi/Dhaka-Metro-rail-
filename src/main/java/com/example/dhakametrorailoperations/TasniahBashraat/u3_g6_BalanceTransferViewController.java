package com.example.dhakametrorailoperations.TasniahBashraat;

import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import java.time.LocalDate;
import java.util.ArrayList;



public class u3_g6_BalanceTransferViewController
{
    @javafx.fxml.FXML
    private TextField newPassIdTextField;
    @javafx.fxml.FXML
    private DatePicker transferDatePicker;
    @javafx.fxml.FXML
    private Label oldPassStatusLabel;
    @javafx.fxml.FXML
    private Label newPassBalanceLabel;
    @javafx.fxml.FXML
    private Label passengerNameLabel;
    @javafx.fxml.FXML
    private Label updatedBalanceLabel;
    @javafx.fxml.FXML
    private Label oldPassBalanceLabel;
    @javafx.fxml.FXML
    private TextArea remarksTextArea;
    @javafx.fxml.FXML
    private Label transferAmountLabel;
    @javafx.fxml.FXML
    private Label newPassStatusLabel;
    @javafx.fxml.FXML
    private Label transferStatusLabel;
    @javafx.fxml.FXML
    private TextField oldPassIdTextField;
    private ArrayList<u3_g6_BalanceTransfer> balanceTransferList;

    @javafx.fxml.FXML
    public void initialize() {
        balanceTransferList = new ArrayList<>();
    }

    @javafx.fxml.FXML
    public void handleVerifyPassesButton() {
        if (oldPassIdTextField.getText().isEmpty()) {
            return;
        }
        if (newPassIdTextField.getText().isEmpty()) {
            return;
        }
        if (oldPassIdTextField.getText().equals(newPassIdTextField.getText())) {
            return;
        }
        if (oldPassStatusLabel.getText().equals("Blocked")) {
            return;
        }
        if (newPassStatusLabel.getText().equals("Blocked")) {
            return;
        }
        transferStatusLabel.setText("Passes Verified");
    }

    @javafx.fxml.FXML
    public void handleBackToDashboardButton(){
    }

    @javafx.fxml.FXML
    public void handleTransferBalanceButton() {
        if (oldPassIdTextField.getText().isEmpty()) {
            return;
        }
        if (newPassIdTextField.getText().isEmpty()) {
            return;
        }
        if (transferDatePicker.getValue() == null) {
            return;
        }
        if (oldPassStatusLabel.getText().equals("Blocked")) {
            return;
        }
        if (newPassStatusLabel.getText().equals("Blocked")) {
            return;
        }
        if (oldPassIdTextField.getText().equals(newPassIdTextField.getText())) {
            return;
        }

        String oldPassId = oldPassIdTextField.getText();
        String newPassId = newPassIdTextField.getText();
        LocalDate transferDate = transferDatePicker.getValue();
        String remarks = remarksTextArea.getText();

        Float transferAmount = Float.parseFloat(oldPassBalanceLabel.getText());

        u3_g6_BalanceTransfer bt = new u3_g6_BalanceTransfer(oldPassId, newPassId, transferAmount, transferDate, remarks, "Completed");
        balanceTransferList.add(bt);
        transferStatusLabel.setText("Completed");

    }

    @javafx.fxml.FXML
    public void handleSearchPassesButton() {
        String oldPassId = oldPassIdTextField.getText();
        String newPassId = newPassIdTextField.getText();
        if (oldPassId.isEmpty()) {
            return;
        }
        if (newPassId.isEmpty()) {
            return;
        }

    }

}
package com.example.dhakametrorailoperations.TasniahBashraat;

import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import java.time.LocalDate;
import java.util.ArrayList;


public class u3_g5_BlockPassViewController
{
    @javafx.fxml.FXML
    private Label passCategoryLabel;
    @javafx.fxml.FXML
    private Label referenceNumberLabel;
    @javafx.fxml.FXML
    private Label requestStatusLabel;
    @javafx.fxml.FXML
    private Label passStatusLabel;
    @javafx.fxml.FXML
    private Label blockingReasonLabel;
    @javafx.fxml.FXML
    private Label passIdLabel;
    @javafx.fxml.FXML
    private Label passengerNameLabel;
    @javafx.fxml.FXML
    private TextField searchTextField;
    @javafx.fxml.FXML
    private TextArea remarksTextArea;
    @javafx.fxml.FXML
    private DatePicker blockingDatePicker;
    @javafx.fxml.FXML
    private Label descriptionLabel;
    private ArrayList<u3_g5_BlockPass> blockPassList;

    @javafx.fxml.FXML
    public void initialize(){
    blockPassList = new ArrayList<>();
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

    @javafx.fxml.FXML
    public void handleRejectRequestButton() {
        if (referenceNumberLabel.getText() == null ||
                referenceNumberLabel.getText().isEmpty()) {
            return;
        }
        if (!requestStatusLabel.getText().equals("Pending")) {
            return;
        }
        requestStatusLabel.setText("Rejected");
    }

    @javafx.fxml.FXML
    public void handleBlockPassButton() {
        if (searchTextField.getText().isEmpty()) {
            return;
        }

        if (blockingDatePicker.getValue() == null) {
            return;
        }

        if (remarksTextArea.getText().isEmpty()) {
            return;
        }

        if (referenceNumberLabel.getText().isEmpty()) {
            return;
        }

        if (passIdLabel.getText().isEmpty()) {
            return;
        }

        if (!requestStatusLabel.getText().equals("Approved")) {
            return;
        }
        if (passStatusLabel.getText().equals("Blocked")) {
            return;
        }

        String referenceNumber = referenceNumberLabel.getText();
        String passId = passIdLabel.getText();
        String blockingReason = blockingReasonLabel.getText();
        String description = descriptionLabel.getText();
        LocalDate blockingDate = blockingDatePicker.getValue();
        String remarks = remarksTextArea.getText();
        String requestStatus = requestStatusLabel.getText();

        u3_g5_BlockPass bp = new u3_g5_BlockPass(referenceNumber, passId, blockingReason, description, blockingDate, remarks, requestStatus
        );

        blockPassList.add(bp);
        passStatusLabel.setText("Blocked");

    }
}
package com.example.dhakametrorailoperations.TasniahBashraat;

import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

public class u3_g7_PassTransactionHistoryViewController
{
    @javafx.fxml.FXML
    private Label passCategoryLabel;
    @javafx.fxml.FXML
    private Label totalTransactionsLabel;
    @javafx.fxml.FXML
    private TableColumn<u3_g7_PassTransactionHistory,Float > amountCol;
    @javafx.fxml.FXML
    private DatePicker startDatePicker;
    @javafx.fxml.FXML
    private TableColumn<u3_g7_PassTransactionHistory, LocalDate> transactionDateCol;
    @javafx.fxml.FXML
    private Label passengerNameLabel;
    @javafx.fxml.FXML
    private TextField searchTextField;
    @javafx.fxml.FXML
    private TableColumn<u3_g7_PassTransactionHistory, String> stationCol;
    @javafx.fxml.FXML
    private TableColumn<u3_g7_PassTransactionHistory, Float> remainingBalanceCol;
    @javafx.fxml.FXML
    private TableColumn<u3_g7_PassTransactionHistory, LocalTime> transactionTimeCol;
    @javafx.fxml.FXML
    private TableView<u3_g7_PassTransactionHistory> transactionTableView;
    @javafx.fxml.FXML
    private DatePicker endDatePicker;
    @javafx.fxml.FXML
    private TableColumn<u3_g7_PassTransactionHistory, String> statusCol;
    @javafx.fxml.FXML
    private Label passStatusLabel;
    @javafx.fxml.FXML
    private TableColumn<u3_g7_PassTransactionHistory, String> transactionTypeCol;
    @javafx.fxml.FXML
    private TableColumn<u3_g7_PassTransactionHistory, String> transactionIdCol;
    private ArrayList<u3_g7_PassTransactionHistory> passTransactionHistoryList;

    @javafx.fxml.FXML
    public void initialize() {
        amountCol.setCellValueFactory(new PropertyValueFactory<>("amount"));
        remainingBalanceCol.setCellValueFactory(new PropertyValueFactory<>("remainingBalance"));
        stationCol.setCellValueFactory(new PropertyValueFactory<>("station"));
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        transactionDateCol.setCellValueFactory(new PropertyValueFactory<>("transactionDate"));
        transactionIdCol.setCellValueFactory(new PropertyValueFactory<>("transactionId"));
        transactionTimeCol.setCellValueFactory(new PropertyValueFactory<>("transactionTime"));
        transactionTypeCol.setCellValueFactory(new PropertyValueFactory<>("transactionType"));

        passTransactionHistoryList = new ArrayList<>();
    }

    @javafx.fxml.FXML
    public void handleFilterTransactionsButton() {
        if (searchTextField.getText().isEmpty()) {
            return;
        }
        if (startDatePicker.getValue() == null) {
            return;
        }
        if (endDatePicker.getValue() == null) {
            return;
        }
        if (startDatePicker.getValue().isAfter(endDatePicker.getValue())) {
            return;
        }
        if (passengerNameLabel.getText().isEmpty()) {
            return;
        }
        if (passStatusLabel.getText().isEmpty()) {
            return;
        }
    }

    @javafx.fxml.FXML
    public void handleSearchPassButton() {
        String passId = searchTextField.getText();
        if (passId.isEmpty()) {
            return;
        }
    }

    @javafx.fxml.FXML
    public void handleViewTransactionsButton() {
        transactionTableView.getItems().clear();
        transactionTableView.getItems().addAll(passTransactionHistoryList);
    }

    @javafx.fxml.FXML
    public void handleBackToDashboardButton() {

    }
}
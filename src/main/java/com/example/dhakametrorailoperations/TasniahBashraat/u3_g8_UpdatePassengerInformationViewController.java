package com.example.dhakametrorailoperations.TasniahBashraat;

import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.util.ArrayList;

public class u3_g8_UpdatePassengerInformationViewController
{
    @javafx.fxml.FXML
    private TableView<u3_g8_UpdatedPassengerInformation> updatedInformationTableView;
    @javafx.fxml.FXML
    private TableColumn<u3_g8_UpdatedPassengerInformation, String> cardTypeCol;
    @javafx.fxml.FXML
    private Label passIdLabel;
    @javafx.fxml.FXML
    private Label currentCardStatusLabel;
    @javafx.fxml.FXML
    private Label passengerNameLabel;
    @javafx.fxml.FXML
    private Label currentCardTypeLabel;
    @javafx.fxml.FXML
    private TextField searchTextField;
    @javafx.fxml.FXML
    private TableColumn<u3_g8_UpdatedPassengerInformation, String> passIdCol;
    @javafx.fxml.FXML
    private TableColumn<u3_g8_UpdatedPassengerInformation, String> cardStatusCol;
    @javafx.fxml.FXML
    private TextField updatedPhoneTextField;
    @javafx.fxml.FXML
    private TableColumn<u3_g8_UpdatedPassengerInformation, String> nameCol;
    @javafx.fxml.FXML
    private TableColumn<u3_g8_UpdatedPassengerInformation, String> phoneNumberCol;
    @javafx.fxml.FXML
    private Label nidLabel;
    @javafx.fxml.FXML
    private TableColumn<u3_g8_UpdatedPassengerInformation, String> nidCol;
    @javafx.fxml.FXML
    private Label dobLabel;
    @javafx.fxml.FXML
    private Label currentPhoneLabel;
    @javafx.fxml.FXML
    private ComboBox<String> updatedCardTypeComboBox;
    private ArrayList<u3_g8_UpdatedPassengerInformation> updatedPassengerInformationList;

    @javafx.fxml.FXML
    public void initialize() {
        cardStatusCol.setCellValueFactory(new PropertyValueFactory<>("cardStatus"));
        cardTypeCol.setCellValueFactory(new PropertyValueFactory<>("cardType"));
        nameCol.setCellValueFactory(new PropertyValueFactory<>("passengerName"));
        nidCol.setCellValueFactory(new PropertyValueFactory<>("nid"));
        passIdCol.setCellValueFactory(new PropertyValueFactory<>("passId"));
        phoneNumberCol.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));

        updatedCardTypeComboBox.getItems().addAll("MRT Pass", "Rapid Pass");


        updatedPassengerInformationList = new ArrayList<>();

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
        updatedInformationTableView.getItems().clear();
        updatedInformationTableView.getItems().addAll(updatedPassengerInformationList);
    }

    @javafx.fxml.FXML
    public void handleSaveChangesButton() {
    }

    @javafx.fxml.FXML
    public void handleValidateInformationButton() {
        if (searchTextField.getText().isEmpty()) {
            return;
        }

        if (updatedPhoneTextField.getText().isEmpty()) {
            return;
        }

        if (updatedCardTypeComboBox.getValue() == null) {
            return;
        }

        if (passIdLabel.getText().isEmpty()) {
            return;
        }

        if (passengerNameLabel.getText().isEmpty()) {
            return;
        }

    }

}


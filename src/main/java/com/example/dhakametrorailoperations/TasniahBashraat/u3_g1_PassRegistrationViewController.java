package com.example.dhakametrorailoperations.TasniahBashraat;

import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.time.LocalDate;
import java.util.ArrayList;

public class u3_g1_PassRegistrationViewController
{
    @javafx.fxml.FXML
    private TableColumn<u3_g1_PassRegistration, String> passengerNameCol;
    @javafx.fxml.FXML
    private TableColumn<u3_g1_PassRegistration, LocalDate> registrationDateCol;
    @javafx.fxml.FXML
    private TextField officerIdTextField;
    @javafx.fxml.FXML
    private TableColumn<u3_g1_PassRegistration, LocalDate> dobCol;
    @javafx.fxml.FXML
    private TextField searchTextField;
    @javafx.fxml.FXML
    private TableView<u3_g1_PassRegistration> applicationTableView;
    @javafx.fxml.FXML
    private TableColumn<u3_g1_PassRegistration, String> passCategoryCol;
    @javafx.fxml.FXML
    private DatePicker processingDatePicker;
    @javafx.fxml.FXML
    private TableColumn<u3_g1_PassRegistration, String> statusCol;
    @javafx.fxml.FXML
    private TableColumn<u3_g1_PassRegistration, String> applicationIdCol;
    @javafx.fxml.FXML
    private TableColumn<u3_g1_PassRegistration,String> phoneNumberCol;
    @javafx.fxml.FXML
    private TextArea remarksTextArea;
    @javafx.fxml.FXML
    private TableColumn<u3_g1_PassRegistration,String> nidCol;
    private ArrayList<u3_g1_PassRegistration> passRegistrationList;

    @javafx.fxml.FXML
    public void initialize() {
        applicationIdCol.setCellValueFactory(new PropertyValueFactory<>("applicationId"));
        dobCol.setCellValueFactory(new PropertyValueFactory<>("dob"));
        nidCol.setCellValueFactory(new PropertyValueFactory<>("nid"));
        passCategoryCol.setCellValueFactory(new PropertyValueFactory<>("passCategory"));
        passengerNameCol.setCellValueFactory(new PropertyValueFactory<>("passengerName"));
        phoneNumberCol.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));
        registrationDateCol.setCellValueFactory(new PropertyValueFactory<>("registrationDate"));
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        passRegistrationList = new ArrayList<>();

    }

    @javafx.fxml.FXML
    public void handleApproveRegistrationButton() {
        if (officerIdTextField.getText().isEmpty()) {
            return;
        }
        if (searchTextField.getText().isEmpty()) {
            return;
        }
        if (processingDatePicker.getValue() == null) {
            return;
        }
    }

    @javafx.fxml.FXML
    public void handleBackToDashboardButton()  {


    }

    @javafx.fxml.FXML
    public void handleRejectRegistrationButton() {
        if (officerIdTextField.getText().isEmpty()) {
            return;
        }

        if (searchTextField.getText().isEmpty()) {
            return;
        }

        if (processingDatePicker.getValue() == null) {
            return;
        }

        String applicationId = searchTextField.getText();

    }

    @javafx.fxml.FXML
    public void handleSearchApplicationButton() {
        String applicationId = searchTextField.getText();
        if (applicationId.isEmpty()) {
            return;
        }

        applicationTableView.getItems().clear();
        applicationTableView.getItems().addAll(passRegistrationList);
    }
}
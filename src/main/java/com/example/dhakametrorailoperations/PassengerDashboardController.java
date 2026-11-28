package com.example.dhakametrorailoperations;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class PassengerDashboardController {
    @FXML private Button verifyTicketButton;

    @FXML
    private void openVerifyTicket() throws IOException {
        openPage("VerifyTicketPass.fxml");
    }

    @FXML
    private void openFineUnauthorized() throws IOException {
        openPage("FineUnauthorizedTravel.fxml");
    }

    @FXML
    private void openSecurityIncident() throws IOException {
        openPage("RegisterSecurityIncident.fxml");
    }

    @FXML
    private void openLostProperty() throws IOException {
        openPage("ManageLostProperty.fxml");
    }

    @FXML
    private void openReleaseProperty() throws IOException {
        openPage("ReleaseRecoveredProperty.fxml");
    }

    @FXML
    private void openRestrictedVisitor() throws IOException {
        openPage("ManageRestrictedVisitor.fxml");
    }

    @FXML
    private void openStationEmergency() throws IOException {
        openPage("HandleStationEmergency.fxml");
    }

    @FXML
    private void openThreatReport() throws IOException {
        openPage("SecurityThreatReport.fxml");
    }

    private void openPage(String fileName) throws IOException {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource(
                        "/com/example/dhakametrorailoperations/Rimi/" + fileName
                )
        );

        Stage stage = (Stage) verifyTicketButton.getScene().getWindow();
        stage.setScene(new Scene(loader.load()));
    }
        }
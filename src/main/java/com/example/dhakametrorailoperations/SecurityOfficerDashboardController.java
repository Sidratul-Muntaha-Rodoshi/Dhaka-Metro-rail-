package com.example.dhakametrorailoperations;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class SecurityOfficerDashboardController{
    @FXML
    private Button verifyTicketButton;

    @FXML
    private Button fineUnauthorizedButton;

    @FXML
    private Button securityIncidentButton;

    @FXML
    private Button stationEmergencyButton;
    @FXML
    private Button manageLastPropertyButton;
    @FXML
    private Button restrictedAreaVisitorButton;
    @FXML
    private Button releaseRecoveredPropertyButton;
    @FXML
    private Button threatReportOCCButton;

    // Initialize
    @FXML
    public void initialize() {
        // Dashboard initialization
    }

    // Goal 1
    @FXML
    private void openVerifyTicket() throws IOException {
        openPage("VerifyTicketPass.fxml");
    }

    // Goal 2
    @FXML
    private void openFineUnauthorized() throws IOException {
        openPage("FineUnauthorizedTravel.fxml");
    }

    // Goal 3
    @FXML
    private void openSecurityIncident() throws IOException {
        openPage("RegisterSecurityIncident.fxml");
    }

    // Goal 4
    @FXML
    private void openLostProperty() throws IOException {
        openPage("ManageLostProperty.fxml");
    }

    // Goal 5
    @FXML
    private void openReleaseProperty() throws IOException {
        openPage("ReleaseRecoveredProperty.fxml");
    }

    // Goal 6
    @FXML
    private void openRestrictedVisitor() throws IOException {
        openPage("ManageRestrictedVisitor.fxml");
    }

    // Goal 7
    @FXML
    private void openStationEmergency() throws IOException {
        openPage("HandleStationEmergency.fxml");
    }

    // Goal 8
    @FXML
    private void openThreatReport() throws IOException {
        openPage("SecurityThreatReport.fxml");
    }

    // Open Goal Pages
    private void openPage(String fileName) throws IOException {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource(
                        "/com/example/dhakametrorailoperations/Rimi/" + fileName
                )
        );

        Stage stage = (Stage) verifyTicketButton.getScene().getWindow();

        stage.setScene(new Scene(loader.load()));
    }

    @FXML
    public void openRestrictedAreaVisitor(ActionEvent actionEvent) {
    }

    @FXML
    public void openThreatReportOCC(ActionEvent actionEvent) {
    }

    @FXML
    public void openManageLostProperty(ActionEvent actionEvent) {
    }

    @FXML
    public void openReleaseRecoveredPropert(ActionEvent actionEvent) {
    }
}
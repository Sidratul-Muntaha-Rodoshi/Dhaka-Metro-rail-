package com.example.dhakametrorailoperations;

public class SecurityOfficer {
    // Common Information
    private String officerId;
    private String officerName;
    private String designation;

    // Goal 1: Verify Ticket / MRT Pass
    private String ticketOrPassNumber;
    private String verificationStatus;

    // Goal 2: Fine Unauthorized Travel
    private String violationId;
    private double fineAmount;

    // Goal 3: Register Security Incident
    private String incidentId;
    private String incidentType;
    private String incidentDate;

    // Goal 4: Manage Lost Property
    private String propertyId;
    private String propertyDescription;

    // Goal 5: Release Recovered Property
    private String ownerName;
    private String releaseDate;

    // Goal 6: Manage Restricted-Area Visitor
    private String visitorId;
    private String visitorName;
    private String accessPurpose;

    // Goal 7: Handle Station Emergency
    private String emergencyType;
    private String emergencyStatus;

    // Goal 8: Submit Security Threat Report to OCC
    private String reportId;
    private String threatDescription;
    private String reportDate;

    public SecurityOfficer(String officerId, String officerName, String designation, String ticketOrPassNumber, String verificationStatus, String violationId, double fineAmount, String incidentId, String incidentType, String incidentDate, String propertyId, String propertyDescription, String ownerName, String releaseDate, String visitorId, String visitorName, String accessPurpose, String emergencyType, String emergencyStatus, String reportId, String threatDescription, String reportDate) {
        this.officerId = officerId;
        this.officerName = officerName;
        this.designation = designation;
        this.ticketOrPassNumber = ticketOrPassNumber;
        this.verificationStatus = verificationStatus;
        this.violationId = violationId;
        this.fineAmount = fineAmount;
        this.incidentId = incidentId;
        this.incidentType = incidentType;
        this.incidentDate = incidentDate;
        this.propertyId = propertyId;
        this.propertyDescription = propertyDescription;
        this.ownerName = ownerName;
        this.releaseDate = releaseDate;
        this.visitorId = visitorId;
        this.visitorName = visitorName;
        this.accessPurpose = accessPurpose;
        this.emergencyType = emergencyType;
        this.emergencyStatus = emergencyStatus;
        this.reportId = reportId;
        this.threatDescription = threatDescription;
        this.reportDate = reportDate;
    }

    public SecurityOfficer() {
    }

    public String getOfficerId() {
        return officerId;
    }

    public void setOfficerId(String officerId) {
        this.officerId = officerId;
    }

    public String getOfficerName() {
        return officerName;
    }

    public void setOfficerName(String officerName) {
        this.officerName = officerName;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getTicketOrPassNumber() {
        return ticketOrPassNumber;
    }

    public void setTicketOrPassNumber(String ticketOrPassNumber) {
        this.ticketOrPassNumber = ticketOrPassNumber;
    }

    public String getVerificationStatus() {
        return verificationStatus;
    }

    public void setVerificationStatus(String verificationStatus) {
        this.verificationStatus = verificationStatus;
    }

    public String getViolationId() {
        return violationId;
    }

    public void setViolationId(String violationId) {
        this.violationId = violationId;
    }

    public double getFineAmount() {
        return fineAmount;
    }

    public void setFineAmount(double fineAmount) {
        this.fineAmount = fineAmount;
    }

    public String getIncidentId() {
        return incidentId;
    }

    public void setIncidentId(String incidentId) {
        this.incidentId = incidentId;
    }

    public String getIncidentType() {
        return incidentType;
    }

    public void setIncidentType(String incidentType) {
        this.incidentType = incidentType;
    }

    public String getIncidentDate() {
        return incidentDate;
    }

    public void setIncidentDate(String incidentDate) {
        this.incidentDate = incidentDate;
    }

    public String getPropertyId() {
        return propertyId;
    }

    public void setPropertyId(String propertyId) {
        this.propertyId = propertyId;
    }

    public String getPropertyDescription() {
        return propertyDescription;
    }

    public void setPropertyDescription(String propertyDescription) {
        this.propertyDescription = propertyDescription;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(String releaseDate) {
        this.releaseDate = releaseDate;
    }

    public String getVisitorId() {
        return visitorId;
    }

    public void setVisitorId(String visitorId) {
        this.visitorId = visitorId;
    }

    public String getVisitorName() {
        return visitorName;
    }

    public void setVisitorName(String visitorName) {
        this.visitorName = visitorName;
    }

    public String getAccessPurpose() {
        return accessPurpose;
    }

    public void setAccessPurpose(String accessPurpose) {
        this.accessPurpose = accessPurpose;
    }

    public String getEmergencyType() {
        return emergencyType;
    }

    public void setEmergencyType(String emergencyType) {
        this.emergencyType = emergencyType;
    }

    public String getEmergencyStatus() {
        return emergencyStatus;
    }

    public void setEmergencyStatus(String emergencyStatus) {
        this.emergencyStatus = emergencyStatus;
    }

    public String getReportId() {
        return reportId;
    }

    public void setReportId(String reportId) {
        this.reportId = reportId;
    }

    public String getThreatDescription() {
        return threatDescription;
    }

    public void setThreatDescription(String threatDescription) {
        this.threatDescription = threatDescription;
    }

    public String getReportDate() {
        return reportDate;
    }

    public void setReportDate(String reportDate) {
        this.reportDate = reportDate;
    }

    @Override
    public String toString() {
        return "SecurityOfficer{" +
                "officerId='" + officerId + '\'' +
                ", officerName='" + officerName + '\'' +
                ", designation='" + designation + '\'' +
                ", ticketOrPassNumber='" + ticketOrPassNumber + '\'' +
                ", verificationStatus='" + verificationStatus + '\'' +
                ", violationId='" + violationId + '\'' +
                ", fineAmount=" + fineAmount +
                ", incidentId='" + incidentId + '\'' +
                ", incidentType='" + incidentType + '\'' +
                ", incidentDate='" + incidentDate + '\'' +
                ", propertyId='" + propertyId + '\'' +
                ", propertyDescription='" + propertyDescription + '\'' +
                ", ownerName='" + ownerName + '\'' +
                ", releaseDate='" + releaseDate + '\'' +
                ", visitorId='" + visitorId + '\'' +
                ", visitorName='" + visitorName + '\'' +
                ", accessPurpose='" + accessPurpose + '\'' +
                ", emergencyType='" + emergencyType + '\'' +
                ", emergencyStatus='" + emergencyStatus + '\'' +
                ", reportId='" + reportId + '\'' +
                ", threatDescription='" + threatDescription + '\'' +
                ", reportDate='" + reportDate + '\'' +
                '}';
    }
}

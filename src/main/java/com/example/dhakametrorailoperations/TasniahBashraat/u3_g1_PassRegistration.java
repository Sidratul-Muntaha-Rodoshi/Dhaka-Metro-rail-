package com.example.dhakametrorailoperations.TasniahBashraat;

import java.time.LocalDate;

public class u3_g1_PassRegistration {
    private String applicationId;
    private String passengerName;
    private String nid;
    private LocalDate dob;
    private String phoneNumber;
    private String passCategory;
    private LocalDate registrationDate;
    private String status;
    private String officerId;
    private LocalDate processingDate;
    private String remarks;

    public u3_g1_PassRegistration(String applicationId, String passengerName, String nid, LocalDate dob, String phoneNumber, String passCategory, LocalDate registrationDate, String status, String officerId, LocalDate processingDate, String remarks) {
        this.applicationId = applicationId;
        this.passengerName = passengerName;
        this.nid = nid;
        this.dob = dob;
        this.phoneNumber = phoneNumber;
        this.passCategory = passCategory;
        this.registrationDate = registrationDate;
        this.status = status;
        this.officerId = officerId;
        this.processingDate = processingDate;
        this.remarks = remarks;
    }

    public String getApplicationId() {
        return applicationId;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public String getNid() {
        return nid;
    }

    public LocalDate getDob() {
        return dob;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getPassCategory() {
        return passCategory;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public String getStatus() {
        return status;
    }

    public String getOfficerId() {
        return officerId;
    }

    public LocalDate getProcessingDate() {
        return processingDate;
    }

    public String getRemarks() {
        return remarks;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public void setProcessingDate(LocalDate processingDate) {
        this.processingDate = processingDate;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    @Override
    public String toString() {
        return "PassRegistration{" +
                "applicationId='" + applicationId + '\'' +
                ", passengerName='" + passengerName + '\'' +
                ", nid='" + nid + '\'' +
                ", dob=" + dob +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", passCategory='" + passCategory + '\'' +
                ", registrationDate=" + registrationDate +
                ", status='" + status + '\'' +
                ", officerId='" + officerId + '\'' +
                ", processingDate=" + processingDate +
                ", remarks='" + remarks + '\'' +
                '}';
    }
}

package com.example.dhakametrorailoperations.TasniahBashraat;

import java.time.LocalDate;

public class u3_g2_PassActivation {
    private String passId;
    private LocalDate activationDate;
    private String activationStatus;
    private String remarks;

    public u3_g2_PassActivation(String passId, LocalDate activationDate, String activationStatus, String remarks) {
        this.passId = passId;
        this.activationDate = activationDate;
        this.activationStatus = activationStatus;
        this.remarks = remarks;
    }

    public String getPassId() {
        return passId;
    }

    public LocalDate getActivationDate() {
        return activationDate;
    }

    public String getActivationStatus() {
        return activationStatus;
    }

    public String getRemarks() {
        return remarks;
    }


    public void setActivationDate(LocalDate activationDate) {
        this.activationDate = activationDate;
    }

    public void setActivationStatus(String activationStatus) {
        this.activationStatus = activationStatus;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    @Override
    public String toString() {
        return "PassActivation{" +
                "passId='" + passId + '\'' +
                ", activationDate=" + activationDate +
                ", activationStatus='" + activationStatus + '\'' +
                ", remarks='" + remarks + '\'' +
                '}';
    }
}

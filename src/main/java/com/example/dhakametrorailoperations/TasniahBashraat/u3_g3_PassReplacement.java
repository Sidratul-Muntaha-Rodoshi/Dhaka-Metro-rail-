package com.example.dhakametrorailoperations.TasniahBashraat;

import java.time.LocalDate;

public class u3_g3_PassReplacement {
    private String requestNumber;
    private String oldPassId;
    private String newPassId;
    private String replacementReason;
    private String requestStatus;
    private LocalDate replacementDate;
    private String remarks;

    public u3_g3_PassReplacement(String requestNumber, String oldPassId, String newPassId, String replacementReason, String requestStatus, LocalDate replacementDate, String remarks) {
        this.requestNumber = requestNumber;
        this.oldPassId = oldPassId;
        this.newPassId = newPassId;
        this.replacementReason = replacementReason;
        this.requestStatus = requestStatus;
        this.replacementDate = replacementDate;
        this.remarks = remarks;
    }

    public String getRequestNumber() {
        return requestNumber;
    }

    public String getOldPassId() {
        return oldPassId;
    }

    public String getNewPassId() {
        return newPassId;
    }

    public String getReplacementReason() {
        return replacementReason;
    }

    public String getRequestStatus() {
        return requestStatus;
    }

    public LocalDate getReplacementDate() {
        return replacementDate;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setNewPassId(String newPassId) {
        this.newPassId = newPassId;
    }

    public void setRequestStatus(String requestStatus) {
        this.requestStatus = requestStatus;
    }

    public void setReplacementDate(LocalDate replacementDate) {
        this.replacementDate = replacementDate;
    }

    public void setRemarks(String remarks) {this.remarks = remarks;
    }

    @Override
    public String toString() {
        return "PassReplacement{" +
                "requestNumber='" + requestNumber + '\'' +
                ", oldPassId='" + oldPassId + '\'' +
                ", newPassId='" + newPassId + '\'' +
                ", replacementReason='" + replacementReason + '\'' +
                ", requestStatus='" + requestStatus + '\'' +
                ", replacementDate=" + replacementDate +
                ", remarks='" + remarks + '\'' +
                '}';
    }
}

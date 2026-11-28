package com.example.dhakametrorailoperations.TasniahBashraat;

import java.time.LocalDate;

public class u3_g5_BlockPass {
    private String referenceNumber;
    private String passId;
    private String blockingReason;
    private String description;
    private LocalDate blockingDate;
    private String remarks;
    private String requestStatus;

    public u3_g5_BlockPass(String referenceNumber, String passId, String blockingReason, String description, LocalDate blockingDate, String remarks, String requestStatus) {
        this.referenceNumber = referenceNumber;
        this.passId = passId;
        this.blockingReason = blockingReason;
        this.description = description;
        this.blockingDate = blockingDate;
        this.remarks = remarks;
        this.requestStatus = requestStatus;
    }

    public String getReferenceNumber() {
        return referenceNumber;
    }

    public String getPassId() {
        return passId;
    }

    public String getBlockingReason() {
        return blockingReason;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getBlockingDate() {
        return blockingDate;
    }

    public String getRemarks() {
        return remarks;
    }

    public String getRequestStatus() {
        return requestStatus;
    }

    public void setBlockingDate(LocalDate blockingDate) {
        this.blockingDate = blockingDate;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public void setRequestStatus(String requestStatus) {
        this.requestStatus = requestStatus;
    }

    @Override
    public String toString() {
        return "BlockPass{" +
                "referenceNumber='" + referenceNumber + '\'' +
                ", passId='" + passId + '\'' +
                ", blockingReason='" + blockingReason + '\'' +
                ", description='" + description + '\'' +
                ", blockingDate=" + blockingDate +
                ", remarks='" + remarks + '\'' +
                ", requestStatus='" + requestStatus + '\'' +
                '}';
    }
}

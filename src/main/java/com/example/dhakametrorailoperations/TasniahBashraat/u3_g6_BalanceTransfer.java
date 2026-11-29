package com.example.dhakametrorailoperations.TasniahBashraat;

import java.time.LocalDate;

public class u3_g6_BalanceTransfer {
    private String oldPassId;
    private String newPassId;
    private Float transferAmount;
    private LocalDate transferDate;
    private String remarks;
    private String transferStatus;

    public u3_g6_BalanceTransfer(String oldPassId, String newPassId, Float transferAmount, LocalDate transferDate, String remarks, String transferStatus) {
        this.oldPassId = oldPassId;
        this.newPassId = newPassId;
        this.transferAmount = transferAmount;
        this.transferDate = transferDate;
        this.remarks = remarks;
        this.transferStatus = transferStatus;
    }

    public String getOldPassId() {
        return oldPassId;
    }

    public void setOldPassId(String oldPassId) {
        this.oldPassId = oldPassId;
    }

    public String getNewPassId() {
        return newPassId;
    }

    public void setNewPassId(String newPassId) {
        this.newPassId = newPassId;
    }

    public Float getTransferAmount() {
        return transferAmount;
    }

    public void setTransferAmount(Float transferAmount) {
        this.transferAmount = transferAmount;
    }

    public LocalDate getTransferDate() {
        return transferDate;
    }

    public void setTransferDate(LocalDate transferDate) {
        this.transferDate = transferDate;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public String getTransferStatus() {
        return transferStatus;
    }

    public void setTransferStatus(String transferStatus) {
        this.transferStatus = transferStatus;
    }

    @Override
    public String toString() {
        return "BalanceTransfer{" +
                "oldPassId='" + oldPassId + '\'' +
                ", newPassId='" + newPassId + '\'' +
                ", transferAmount=" + transferAmount +
                ", transferDate=" + transferDate +
                ", remarks='" + remarks + '\'' +
                ", transferStatus='" + transferStatus + '\'' +
                '}';
    }
}

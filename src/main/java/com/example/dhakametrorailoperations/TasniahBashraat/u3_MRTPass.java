package com.example.dhakametrorailoperations.TasniahBashraat;

import java.time.LocalDate;

public class u3_MRTPass {
    private String passId;
    private String passengerId;
    private String passCategory;
    private Float currentBalance;
    private String passStatus;
    private LocalDate issueDate;
    private LocalDate activationDate;

    public u3_MRTPass(String passId, String passengerId, String passCategory, Float currentBalance, String passStatus, LocalDate issueDate, LocalDate activationDate) {
        this.passId = passId;
        this.passengerId = passengerId;
        this.passCategory = passCategory;
        this.currentBalance = currentBalance;
        this.passStatus = passStatus;
        this.issueDate = issueDate;
        this.activationDate = activationDate;
    }

    public String getPassId() {
        return passId;
    }

    public String getPassengerId() {
        return passengerId;
    }

    public String getPassCategory() {
        return passCategory;
    }

    public Float getCurrentBalance() {
        return currentBalance;
    }

    public String getPassStatus() {
        return passStatus;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public LocalDate getActivationDate() {
        return activationDate;
    }


    public void setPassCategory(String passCategory) {
        this.passCategory = passCategory;
    }

    public void setCurrentBalance(Float currentBalance) {
        this.currentBalance = currentBalance;
    }

    public void setPassStatus(String passStatus) {
        this.passStatus = passStatus;
    }

    public void setActivationDate(LocalDate activationDate) {
        this.activationDate = activationDate;
    }

    @Override
    public String toString() {
        return "MRTPass{" +
                "passId='" + passId + '\'' +
                ", passengerId='" + passengerId + '\'' +
                ", passCategory='" + passCategory + '\'' +
                ", currentBalance=" + currentBalance +
                ", passStatus='" + passStatus + '\'' +
                ", issueDate=" + issueDate +
                ", activationDate=" + activationDate +
                '}';
    }
}

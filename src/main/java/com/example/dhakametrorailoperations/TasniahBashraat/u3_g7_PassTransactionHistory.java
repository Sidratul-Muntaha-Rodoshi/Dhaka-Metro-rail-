package com.example.dhakametrorailoperations.TasniahBashraat;

import java.time.LocalDate;
import java.time.LocalTime;

public class u3_g7_PassTransactionHistory {
    private String transactionId;
    private String passId;
    private LocalDate transactionDate;
    private LocalTime transactionTime;
    private String station;
    private String transactionType;
    private Float amount;
    private Float remainingBalance;
    private String status;

    public u3_g7_PassTransactionHistory(String transactionId, String passId, LocalDate transactionDate, LocalTime transactionTime, String station, String transactionType, Float amount, Float remainingBalance, String status) {
        this.transactionId = transactionId;
        this.passId = passId;
        this.transactionDate = transactionDate;
        this.transactionTime = transactionTime;
        this.station = station;
        this.transactionType = transactionType;
        this.amount = amount;
        this.remainingBalance = remainingBalance;
        this.status = status;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getPassId() {
        return passId;
    }

    public LocalDate getTransactionDate() {
        return transactionDate;
    }

    public LocalTime getTransactionTime() {
        return transactionTime;
    }

    public String getStation() {
        return station;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public Float getAmount() {
        return amount;
    }

    public Float getRemainingBalance() {
        return remainingBalance;
    }

    public String getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return "PassTransactionHistory{" +
                "transactionId='" + transactionId + '\'' +
                ", passId='" + passId + '\'' +
                ", transactionDate=" + transactionDate +
                ", transactionTime=" + transactionTime +
                ", station='" + station + '\'' +
                ", transactionType='" + transactionType + '\'' +
                ", amount=" + amount +
                ", remainingBalance=" + remainingBalance +
                ", status='" + status + '\'' +
                '}';
    }
}

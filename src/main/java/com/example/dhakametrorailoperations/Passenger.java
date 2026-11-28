package com.example.dhakametrorailoperations;

public class Passenger {

    // Common Information
    private String passengerId;
    private String passengerName;
    private String phoneNumber;

    // Goal 1: Purchase E-Ticket
    private String ticketId;
    private String journeyFrom;
    private String journeyTo;
    private double ticketAmount;

    // Goal 2: Ticket Entry & Exit
    private String entryStation;
    private String exitStation;

    // Goal 3: Overstay Penalty
    private int overstayMinutes;
    private double penaltyAmount;

    // Goal 4: Recharge MRT Pass
    private String passNumber;
    private double rechargeAmount;

    // Goal 5: Apply New MRT Pass
    private String passType;

    // Goal 6: Lock Lost MRT Pass
    private String lostPassNumber;

    // Goal 7: Replacement Pass
    private String replacementReason;

    // Goal 8: Travel & Payment History
    private String transactionId;
    private double paymentAmount;
    private String paymentMethod;
    private String transactionDate;

    public Passenger(String passengerId, String passengerName, String phoneNumber, String ticketId, String journeyFrom, String journeyTo, double ticketAmount, String entryStation, String exitStation, int overstayMinutes, double penaltyAmount, String passNumber, double rechargeAmount, String passType, String lostPassNumber, String replacementReason, String transactionId, double paymentAmount, String paymentMethod, String transactionDate) {
        this.passengerId = passengerId;
        this.passengerName = passengerName;
        this.phoneNumber = phoneNumber;
        this.ticketId = ticketId;
        this.journeyFrom = journeyFrom;
        this.journeyTo = journeyTo;
        this.ticketAmount = ticketAmount;
        this.entryStation = entryStation;
        this.exitStation = exitStation;
        this.overstayMinutes = overstayMinutes;
        this.penaltyAmount = penaltyAmount;
        this.passNumber = passNumber;
        this.rechargeAmount = rechargeAmount;
        this.passType = passType;
        this.lostPassNumber = lostPassNumber;
        this.replacementReason = replacementReason;
        this.transactionId = transactionId;
        this.paymentAmount = paymentAmount;
        this.paymentMethod = paymentMethod;
        this.transactionDate = transactionDate;
    }

    public Passenger() {
    }

    public String getPassengerId() {
        return passengerId;
    }

    public void setPassengerId(String passengerId) {
        this.passengerId = passengerId;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getTicketId() {
        return ticketId;
    }

    public void setTicketId(String ticketId) {
        this.ticketId = ticketId;
    }

    public String getJourneyFrom() {
        return journeyFrom;
    }

    public void setJourneyFrom(String journeyFrom) {
        this.journeyFrom = journeyFrom;
    }

    public String getJourneyTo() {
        return journeyTo;
    }

    public void setJourneyTo(String journeyTo) {
        this.journeyTo = journeyTo;
    }

    public double getTicketAmount() {
        return ticketAmount;
    }

    public void setTicketAmount(double ticketAmount) {
        this.ticketAmount = ticketAmount;
    }

    public String getEntryStation() {
        return entryStation;
    }

    public void setEntryStation(String entryStation) {
        this.entryStation = entryStation;
    }

    public String getExitStation() {
        return exitStation;
    }

    public void setExitStation(String exitStation) {
        this.exitStation = exitStation;
    }

    public int getOverstayMinutes() {
        return overstayMinutes;
    }

    public void setOverstayMinutes(int overstayMinutes) {
        this.overstayMinutes = overstayMinutes;
    }

    public double getPenaltyAmount() {
        return penaltyAmount;
    }

    public void setPenaltyAmount(double penaltyAmount) {
        this.penaltyAmount = penaltyAmount;
    }

    public String getPassNumber() {
        return passNumber;
    }

    public void setPassNumber(String passNumber) {
        this.passNumber = passNumber;
    }

    public double getRechargeAmount() {
        return rechargeAmount;
    }

    public void setRechargeAmount(double rechargeAmount) {
        this.rechargeAmount = rechargeAmount;
    }

    public String getPassType() {
        return passType;
    }

    public void setPassType(String passType) {
        this.passType = passType;
    }

    public String getLostPassNumber() {
        return lostPassNumber;
    }

    public void setLostPassNumber(String lostPassNumber) {
        this.lostPassNumber = lostPassNumber;
    }

    public String getReplacementReason() {
        return replacementReason;
    }

    public void setReplacementReason(String replacementReason) {
        this.replacementReason = replacementReason;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public double getPaymentAmount() {
        return paymentAmount;
    }

    public void setPaymentAmount(double paymentAmount) {
        this.paymentAmount = paymentAmount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(String transactionDate) {
        this.transactionDate = transactionDate;
    }

    @Override
    public String toString() {
        return "Passenger{" +
                "passengerId='" + passengerId + '\'' +
                ", passengerName='" + passengerName + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", ticketId='" + ticketId + '\'' +
                ", journeyFrom='" + journeyFrom + '\'' +
                ", journeyTo='" + journeyTo + '\'' +
                ", ticketAmount=" + ticketAmount +
                ", entryStation='" + entryStation + '\'' +
                ", exitStation='" + exitStation + '\'' +
                ", overstayMinutes=" + overstayMinutes +
                ", penaltyAmount=" + penaltyAmount +
                ", passNumber='" + passNumber + '\'' +
                ", rechargeAmount=" + rechargeAmount +
                ", passType='" + passType + '\'' +
                ", lostPassNumber='" + lostPassNumber + '\'' +
                ", replacementReason='" + replacementReason + '\'' +
                ", transactionId='" + transactionId + '\'' +
                ", paymentAmount=" + paymentAmount +
                ", paymentMethod='" + paymentMethod + '\'' +
                ", transactionDate='" + transactionDate + '\'' +
                '}';
    }
}

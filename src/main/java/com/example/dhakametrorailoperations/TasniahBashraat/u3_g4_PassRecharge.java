package com.example.dhakametrorailoperations.TasniahBashraat;

import java.time.LocalDate;

public class u3_g4_PassRecharge {
    private String passId;
    private Float rechargeAmount;
    private String paymentType;
    private LocalDate rechargeDate;

    public u3_g4_PassRecharge(String passId, Float rechargeAmount, String paymentType, LocalDate rechargeDate) {
        this.passId = passId;
        this.rechargeAmount = rechargeAmount;
        this.paymentType = paymentType;
        this.rechargeDate = rechargeDate;
    }

    public String getPassId() {
        return passId;
    }

    public void setPassId(String passId) {
        this.passId = passId;
    }

    public Float getRechargeAmount() {
        return rechargeAmount;
    }

    public void setRechargeAmount(Float rechargeAmount) {
        this.rechargeAmount = rechargeAmount;
    }

    public String getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(String paymentType) {
        this.paymentType = paymentType;
    }

    public LocalDate getRechargeDate() {
        return rechargeDate;
    }

    public void setRechargeDate(LocalDate rechargeDate) {
        this.rechargeDate = rechargeDate;
    }

    @Override
    public String toString() {
        return "PassRecharge{" +
                "passId='" + passId + '\'' +
                ", rechargeAmount=" + rechargeAmount +
                ", paymentType='" + paymentType + '\'' +
                ", rechargeDate=" + rechargeDate +
                '}';
    }
}

package com.example.dhakametrorailoperations.TasniahBashraat;

public class u3_g8_UpdatedPassengerInformation {
    private String passId;
    private String passengerName;
    private String nid;
    private String phoneNumber;
    private String cardType;
    private String cardStatus;

    public u3_g8_UpdatedPassengerInformation(String passId, String passengerName, String nid, String phoneNumber, String cardType, String cardStatus) {
        this.passId = passId;
        this.passengerName = passengerName;
        this.nid = nid;
        this.phoneNumber = phoneNumber;
        this.cardType = cardType;
        this.cardStatus = cardStatus;
    }

    public String getPassId() {
        return passId;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public String getNid() {
        return nid;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getCardType() {
        return cardType;
    }

    public String getCardStatus() {
        return cardStatus;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setCardType(String cardType) {
        this.cardType = cardType;
    }

    @Override
    public String toString() {
        return "UpdatedPassengerInformation{" +
                "passId='" + passId + '\'' +
                ", passengerName='" + passengerName + '\'' +
                ", nid='" + nid + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", cardType='" + cardType + '\'' +
                ", cardStatus='" + cardStatus + '\'' +
                '}';
    }
}

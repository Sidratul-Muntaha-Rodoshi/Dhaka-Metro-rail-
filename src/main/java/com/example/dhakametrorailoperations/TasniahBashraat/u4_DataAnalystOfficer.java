package com.example.dhakametrorailoperations.TasniahBashraat;

public class u4_DataAnalystOfficer {
    private int officerId;
    private String name;

    public u4_DataAnalystOfficer(int officerId, String name) {
        this.officerId = officerId;
        this.name = name;
    }

    public int getOfficerId() {
        return officerId;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "u4_DataAnalystOfficer{" +
                "officerId=" + officerId +
                ", name='" + name + '\'' +
                '}';
    }
}

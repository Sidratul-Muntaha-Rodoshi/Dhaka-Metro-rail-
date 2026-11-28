package com.example.dhakametrorailoperations.TasniahBashraat;

public class u3_MRTPassOfficer {
    private int officerId;
    private String name;

    public u3_MRTPassOfficer(int officerId, String name) {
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
        return "u3_MRTPassOfficer{" +
                "officerId=" + officerId +
                ", name='" + name + '\'' +
                '}';
    }
}

package com.bloodbank.beans;

// BloodType class
public class BloodType {
    private int id;
    private String bloodType;
    private String rhType;

    public BloodType() {}

    public BloodType(int id, String bloodType, String rhType) {
        this.id = id;
        this.bloodType = bloodType;
        this.rhType = rhType;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getBloodType() {
        return bloodType;
    }

    public void setBloodType(String bloodType) {
        this.bloodType = bloodType;
    }

    public String getRhType() {
        return rhType;
    }

    public void setRhType(String rhType) {
        this.rhType = rhType;
    }

    @Override
    public String toString() {
        return bloodType + " " + rhType;
    }
}
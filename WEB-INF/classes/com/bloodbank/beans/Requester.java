// Requester class
package com.bloodbank.beans;

import java.sql.Timestamp;

public class Requester {
    private int id;
    private String name;
    private BloodType bloodType;
    private String phoneNumber;
    private Timestamp registrationDate;

    public Requester() {}

    public Requester(int id, String name, BloodType bloodType, String phoneNumber, Timestamp registrationDate) {
        this.id = id;
        this.name = name;
        this.bloodType = bloodType;
        this.phoneNumber = phoneNumber;
        this.registrationDate = registrationDate;
    }

    // Getters and setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BloodType getBloodType() {
        return bloodType;
    }

    public void setBloodType(BloodType bloodType) {
        this.bloodType = bloodType;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public Timestamp getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(Timestamp registrationDate) {
        this.registrationDate = registrationDate;
    }
}
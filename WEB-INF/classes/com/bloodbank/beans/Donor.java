// Donor class
package com.bloodbank.beans;

import java.sql.Timestamp;

public class Donor {
    private int id;
    private String name;
    private int age;
    private BloodType bloodType;
    private String gender;
    private String phoneNumber;
    private Timestamp registrationDate;
    private String status;

    public Donor() {}

    public Donor(int id, String name, int age, BloodType bloodType, String gender, 
                 String phoneNumber, Timestamp registrationDate, String status) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.bloodType = bloodType;
        this.gender = gender;
        this.phoneNumber = phoneNumber;
        this.registrationDate = registrationDate;
        this.status = status;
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

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public BloodType getBloodType() {
        return bloodType;
    }

    public void setBloodType(BloodType bloodType) {
        this.bloodType = bloodType;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
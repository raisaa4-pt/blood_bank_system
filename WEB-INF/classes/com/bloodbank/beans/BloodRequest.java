// BloodRequest class
package com.bloodbank.beans;

import java.sql.Timestamp;

public class BloodRequest {
    private int id;
    private Requester requester;
    private BloodType bloodType;
    private int quantity;
    private Timestamp requestDate;
    private String status;

    public BloodRequest() {}

    public BloodRequest(int id, Requester requester, BloodType bloodType, int quantity, 
                        Timestamp requestDate, String status) {
        this.id = id;
        this.requester = requester;
        this.bloodType = bloodType;
        this.quantity = quantity;
        this.requestDate = requestDate;
        this.status = status;
    }

    // Getters and setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Requester getRequester() {
        return requester;
    }

    public void setRequester(Requester requester) {
        this.requester = requester;
    }

    public BloodType getBloodType() {
        return bloodType;
    }

    public void setBloodType(BloodType bloodType) {
        this.bloodType = bloodType;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Timestamp getRequestDate() {
        return requestDate;
    }

    public void setRequestDate(Timestamp requestDate) {
        this.requestDate = requestDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
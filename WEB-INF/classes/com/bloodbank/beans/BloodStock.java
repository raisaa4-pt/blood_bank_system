// BloodStock class
package com.bloodbank.beans;

import java.sql.Timestamp;

public class BloodStock {
    private int id;
    private BloodType bloodType;
    private int quantity;
    private int minQuantity;
    private Timestamp lastUpdated;

    public BloodStock() {}

    public BloodStock(int id, BloodType bloodType, int quantity, int minQuantity, Timestamp lastUpdated) {
        this.id = id;
        this.bloodType = bloodType;
        this.quantity = quantity;
        this.minQuantity = minQuantity;
        this.lastUpdated = lastUpdated;
    }

    // Getters and setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public int getMinQuantity() {
        return minQuantity;
    }

    public void setMinQuantity(int minQuantity) {
        this.minQuantity = minQuantity;
    }

    public Timestamp getLastUpdated() {
        return lastUpdated;
    }

    public void setLastUpdated(Timestamp lastUpdated) {
        this.lastUpdated = lastUpdated;
    }

    public boolean isLowStock() {
        return quantity < minQuantity;
    }
}
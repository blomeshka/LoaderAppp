package com.loaderapp;

import java.io.Serializable;

public class Order implements Serializable {
    private String id;
    private String address;
    private String dateTime;
    private String description;
    private String pricePerHour;
    private String status; // "available", "taken"
    private String takenBy; // имя грузчика
    
    public Order() {
        this.id = String.valueOf(System.currentTimeMillis());
        this.status = "available";
    }
    
    public Order(String address, String dateTime, String description, String pricePerHour) {
        this();
        this.address = address;
        this.dateTime = dateTime;
        this.description = description;
        this.pricePerHour = pricePerHour;
    }
    
    // Getters
    public String getId() { return id; }
    public String getAddress() { return address; }
    public String getDateTime() { return dateTime; }
    public String getDescription() { return description; }
    public String getPricePerHour() { return pricePerHour; }
    public String getStatus() { return status; }
    public String getTakenBy() { return takenBy; }
    
    // Setters
    public void setId(String id) { this.id = id; }
    public void setAddress(String address) { this.address = address; }
    public void setDateTime(String dateTime) { this.dateTime = dateTime; }
    public void setDescription(String description) { this.description = description; }
    public void setPricePerHour(String pricePerHour) { this.pricePerHour = pricePerHour; }
    public void setStatus(String status) { this.status = status; }
    public void setTakenBy(String takenBy) { this.takenBy = takenBy; }
}

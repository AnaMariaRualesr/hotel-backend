package com.hotel.demo.model;

import com.hotel.demo.enums.RoomType;

public class Room {

    private String id;
    private String number;
    private RoomType type;
    private double basePrice;
    private boolean available;

    public Room(String id, String number, RoomType type, double basePrice) {
        this.id = id;
        this.number = number;
        this.type = type;
        this.basePrice = basePrice;
        this.available = true;
    }

    public String getId() { return id; }
    public String getNumber() { return number; }
    public RoomType getType() { return type; }
    public double getBasePrice() { return basePrice; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
}
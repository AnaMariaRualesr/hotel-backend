package com.hotel.demo.dto;

import java.util.List;

public class ReservationDTO {

    private String reservationId;
    private String guestName;
    private String guestEmail;
    private String guestDocument;
    private String roomId;
    private String roomNumber;
    private String roomType;
    private double basePrice;
    private double totalPrice;
    private String checkInDate;
    private String checkOutDate;
    private String status;
    private String digitalKey;
    private boolean highSeason;
    private List<String> services;

    public String getReservationId() { return reservationId; }
    public void setReservationId(String reservationId) { this.reservationId = reservationId; }
    public String getGuestName() { return guestName; }
    public void setGuestName(String guestName) { this.guestName = guestName; }
    public String getGuestEmail() { return guestEmail; }
    public void setGuestEmail(String guestEmail) { this.guestEmail = guestEmail; }
    public String getGuestDocument() { return guestDocument; }
    public void setGuestDocument(String guestDocument) { this.guestDocument = guestDocument; }
    public String getRoomId() { return roomId; }
    public void setRoomId(String roomId) { this.roomId = roomId; }
    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }
    public String getRoomType() { return roomType; }
    public void setRoomType(String roomType) { this.roomType = roomType; }
    public double getBasePrice() { return basePrice; }
    public void setBasePrice(double basePrice) { this.basePrice = basePrice; }
    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }
    public String getCheckInDate() { return checkInDate; }
    public void setCheckInDate(String checkInDate) { this.checkInDate = checkInDate; }
    public String getCheckOutDate() { return checkOutDate; }
    public void setCheckOutDate(String checkOutDate) { this.checkOutDate = checkOutDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getDigitalKey() { return digitalKey; }
    public void setDigitalKey(String digitalKey) { this.digitalKey = digitalKey; }
    public boolean isHighSeason() { return highSeason; }
    public void setHighSeason(boolean highSeason) { this.highSeason = highSeason; }
    public List<String> getServices() { return services; }
    public void setServices(List<String> services) { this.services = services; }
}

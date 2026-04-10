package com.hotel.demo.dto;

import java.util.Map;

public class InvoiceDTO {

    private String reservationId;
    private String guestName;
    private double roomTotal;
    private double servicesTotal;
    private double grandTotal;
    private Map<String, Double> serviceBreakdown;
    private int numberOfNights;

    public String getReservationId() { return reservationId; }
    public void setReservationId(String reservationId) { this.reservationId = reservationId; }
    public String getGuestName() { return guestName; }
    public void setGuestName(String guestName) { this.guestName = guestName; }
    public double getRoomTotal() { return roomTotal; }
    public void setRoomTotal(double roomTotal) { this.roomTotal = roomTotal; }
    public double getServicesTotal() { return servicesTotal; }
    public void setServicesTotal(double servicesTotal) { this.servicesTotal = servicesTotal; }
    public double getGrandTotal() { return grandTotal; }
    public void setGrandTotal(double grandTotal) { this.grandTotal = grandTotal; }
    public Map<String, Double> getServiceBreakdown() { return serviceBreakdown; }
    public void setServiceBreakdown(Map<String, Double> serviceBreakdown) { this.serviceBreakdown = serviceBreakdown; }
    public int getNumberOfNights() { return numberOfNights; }
    public void setNumberOfNights(int numberOfNights) { this.numberOfNights = numberOfNights; }
}
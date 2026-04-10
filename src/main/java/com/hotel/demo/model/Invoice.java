package com.hotel.demo.model;

import java.util.Map;

public class Invoice {

    private String reservationId;
    private String guestName;
    private double roomTotal;
    private double servicesTotal;
    private double grandTotal;
    private Map<String, Double> serviceBreakdown;
    private int numberOfNights;

    public Invoice(String reservationId, String guestName, double roomTotal,
                   double servicesTotal, Map<String, Double> serviceBreakdown,
                   int numberOfNights) {
        this.reservationId = reservationId;
        this.guestName = guestName;
        this.roomTotal = roomTotal;
        this.servicesTotal = servicesTotal;
        this.grandTotal = roomTotal + servicesTotal;
        this.serviceBreakdown = serviceBreakdown;
        this.numberOfNights = numberOfNights;
    }

    public String getReservationId() { return reservationId; }
    public String getGuestName() { return guestName; }
    public double getRoomTotal() { return roomTotal; }
    public double getServicesTotal() { return servicesTotal; }
    public double getGrandTotal() { return grandTotal; }
    public Map<String, Double> getServiceBreakdown() { return serviceBreakdown; }
    public int getNumberOfNights() { return numberOfNights; }
}
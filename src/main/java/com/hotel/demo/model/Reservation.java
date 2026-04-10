package com.hotel.demo.model;

import com.hotel.demo.enums.ReservationStatus;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Reservation {

    private String id;
    private String guestName;
    private String guestEmail;
    private String guestDocument;
    private Room room;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private ReservationStatus status;
    private List<AdditionalService> services;
    private String digitalKey;

    public Reservation(String id, String guestName, String guestEmail,
                       String guestDocument, Room room,
                       LocalDate checkInDate, LocalDate checkOutDate) {
        this.id = id;
        this.guestName = guestName;
        this.guestEmail = guestEmail;
        this.guestDocument = guestDocument;
        this.room = room;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.status = ReservationStatus.CONFIRMED;
        this.services = new ArrayList<>();
    }

    public String getId() { return id; }
    public String getGuestName() { return guestName; }
    public String getGuestEmail() { return guestEmail; }
    public String getGuestDocument() { return guestDocument; }
    public Room getRoom() { return room; }
    public LocalDate getCheckInDate() { return checkInDate; }
    public LocalDate getCheckOutDate() { return checkOutDate; }
    public ReservationStatus getStatus() { return status; }
    public void setStatus(ReservationStatus status) { this.status = status; }
    public List<AdditionalService> getServices() { return services; }
    public void addService(AdditionalService service) { this.services.add(service); }
    public String getDigitalKey() { return digitalKey; }
    public void setDigitalKey(String digitalKey) { this.digitalKey = digitalKey; }
}
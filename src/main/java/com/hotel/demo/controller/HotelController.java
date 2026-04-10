package com.hotel.demo.controller;

import com.hotel.demo.dto.InvoiceDTO;
import com.hotel.demo.dto.ReservationDTO;
import com.hotel.demo.enums.RoomType;
import com.hotel.demo.enums.ServiceType;
import com.hotel.demo.facade.HotelFacade;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/hotel")
public class HotelController {

    private final HotelFacade hotelFacade;

    public HotelController(HotelFacade hotelFacade) {
        this.hotelFacade = hotelFacade;
    }

    @GetMapping("/availability")
    public ResponseEntity<List<ReservationDTO>> getAvailability(
            @RequestParam String checkIn,
            @RequestParam String checkOut,
            @RequestParam(required = false) String type) {
        RoomType roomType = (type != null && !type.isBlank()) ? RoomType.valueOf(type) : null;
        return ResponseEntity.ok(hotelFacade.getAvailableRooms(
            LocalDate.parse(checkIn), LocalDate.parse(checkOut), roomType
        ));
    }

    @PostMapping("/reserve")
    public ResponseEntity<ReservationDTO> reserve(@RequestBody ReservationDTO dto) {
        return ResponseEntity.ok(hotelFacade.createReservation(dto));
    }

    @PostMapping("/services/{reservationId}")
    public ResponseEntity<ReservationDTO> addService(
            @PathVariable String reservationId,
            @RequestParam String serviceType) {
        return ResponseEntity.ok(hotelFacade.addService(reservationId, ServiceType.valueOf(serviceType)));
    }

    @PutMapping("/checkin/{reservationId}")
    public ResponseEntity<String> checkIn(@PathVariable String reservationId) {
        return ResponseEntity.ok(hotelFacade.performCheckIn(reservationId));
    }

    @PutMapping("/checkout/{reservationId}")
    public ResponseEntity<InvoiceDTO> checkOut(@PathVariable String reservationId) {
        return ResponseEntity.ok(hotelFacade.performCheckOut(reservationId));
    }

    @GetMapping("/reservation/{reservationId}")
    public ResponseEntity<ReservationDTO> getReservation(@PathVariable String reservationId) {
        return ResponseEntity.ok(hotelFacade.getReservation(reservationId));
    }
}
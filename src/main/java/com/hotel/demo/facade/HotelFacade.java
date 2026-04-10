package com.hotel.demo.facade;

import com.hotel.demo.dto.InvoiceDTO;
import com.hotel.demo.dto.ReservationDTO;
import com.hotel.demo.enums.ReservationStatus;
import com.hotel.demo.enums.RoomType;
import com.hotel.demo.enums.ServiceType;
import com.hotel.demo.model.*;
import com.hotel.demo.subsystems.*;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class HotelFacade {

    private final RoomService roomService;
    private final RateService rateService;
    private final AdditionalServiceManager additionalServiceManager;
    private final BillingService billingService;
    private final AccessService accessService;
    private final Map<String, Reservation> reservations = new HashMap<>();

    public HotelFacade(RoomService roomService, RateService rateService,
                       AdditionalServiceManager additionalServiceManager,
                       BillingService billingService, AccessService accessService) {
        this.roomService = roomService;
        this.rateService = rateService;
        this.additionalServiceManager = additionalServiceManager;
        this.billingService = billingService;
        this.accessService = accessService;
    }

    public List<ReservationDTO> getAvailableRooms(LocalDate checkIn, LocalDate checkOut, RoomType type) {
        return roomService.getAvailableRooms(type).stream().map(room -> {
            double total = rateService.calculateTotal(room.getBasePrice(), checkIn, checkOut);
            ReservationDTO dto = new ReservationDTO();
            dto.setRoomId(room.getId());
            dto.setRoomNumber(room.getNumber());
            dto.setRoomType(room.getType().name());
            dto.setBasePrice(room.getBasePrice());
            dto.setTotalPrice(total);
            dto.setHighSeason(rateService.isHighSeason(checkIn));
            dto.setCheckInDate(checkIn.toString());
            dto.setCheckOutDate(checkOut.toString());
            return dto;
        }).collect(Collectors.toList());
    }

    public ReservationDTO createReservation(ReservationDTO dto) {
        Room room = roomService.findById(dto.getRoomId());
        LocalDate checkIn = LocalDate.parse(dto.getCheckInDate());
        LocalDate checkOut = LocalDate.parse(dto.getCheckOutDate());

        String reservationId = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        Reservation reservation = new Reservation(
            reservationId, dto.getGuestName(), dto.getGuestEmail(),
            dto.getGuestDocument(), room, checkIn, checkOut
        );

        roomService.reserveRoom(room.getId());
        reservations.put(reservationId, reservation);
        return buildReservationDTO(reservation);
    }

    public ReservationDTO addService(String reservationId, ServiceType serviceType) {
        Reservation reservation = reservations.get(reservationId);
        long nights = reservation.getCheckOutDate().toEpochDay() -
                      reservation.getCheckInDate().toEpochDay();
        AdditionalService service = additionalServiceManager.createService(serviceType, nights);
        reservation.addService(service);
        return buildReservationDTO(reservation);
    }

    public String performCheckIn(String reservationId) {
        Reservation reservation = reservations.get(reservationId);
        String key = accessService.generateDigitalKey();
        reservation.setDigitalKey(key);
        reservation.setStatus(ReservationStatus.CHECKED_IN);
        return key;
    }

    public InvoiceDTO performCheckOut(String reservationId) {
        Reservation reservation = reservations.get(reservationId);
        reservation.setStatus(ReservationStatus.CHECKED_OUT);
        roomService.releaseRoom(reservation.getRoom().getId());
        Invoice invoice = billingService.generateInvoice(reservation);
        return buildInvoiceDTO(invoice);
    }

    public ReservationDTO getReservation(String reservationId) {
        return buildReservationDTO(reservations.get(reservationId));
    }

    private ReservationDTO buildReservationDTO(Reservation r) {
        ReservationDTO dto = new ReservationDTO();
        dto.setReservationId(r.getId());
        dto.setGuestName(r.getGuestName());
        dto.setGuestEmail(r.getGuestEmail());
        dto.setGuestDocument(r.getGuestDocument());
        dto.setRoomId(r.getRoom().getId());
        dto.setRoomNumber(r.getRoom().getNumber());
        dto.setRoomType(r.getRoom().getType().name());
        dto.setBasePrice(r.getRoom().getBasePrice());
        dto.setCheckInDate(r.getCheckInDate().toString());
        dto.setCheckOutDate(r.getCheckOutDate().toString());
        dto.setStatus(r.getStatus().name());
        dto.setDigitalKey(r.getDigitalKey());
        dto.setTotalPrice(rateService.calculateTotal(
            r.getRoom().getBasePrice(), r.getCheckInDate(), r.getCheckOutDate()
        ));
        dto.setServices(r.getServices().stream()
            .map(s -> s.getType().name() + ": $" + s.getCost())
            .collect(Collectors.toList()));
        return dto;
    }

    private InvoiceDTO buildInvoiceDTO(Invoice invoice) {
        InvoiceDTO dto = new InvoiceDTO();
        dto.setReservationId(invoice.getReservationId());
        dto.setGuestName(invoice.getGuestName());
        dto.setRoomTotal(invoice.getRoomTotal());
        dto.setServicesTotal(invoice.getServicesTotal());
        dto.setGrandTotal(invoice.getGrandTotal());
        dto.setServiceBreakdown(invoice.getServiceBreakdown());
        dto.setNumberOfNights(invoice.getNumberOfNights());
        return dto;
    }
}
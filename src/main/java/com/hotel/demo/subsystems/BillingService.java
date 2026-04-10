package com.hotel.demo.subsystems;

import com.hotel.demo.model.AdditionalService;
import com.hotel.demo.model.Invoice;
import com.hotel.demo.model.Reservation;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class BillingService {

    private final RateService rateService;

    public BillingService(RateService rateService) {
        this.rateService = rateService;
    }

    public Invoice generateInvoice(Reservation reservation) {
        long nights = reservation.getCheckOutDate().toEpochDay() -
                      reservation.getCheckInDate().toEpochDay();

        double roomTotal = rateService.calculateTotal(
            reservation.getRoom().getBasePrice(),
            reservation.getCheckInDate(),
            reservation.getCheckOutDate()
        );

        Map<String, Double> serviceBreakdown = new HashMap<>();
        double servicesTotal = 0;

        for (AdditionalService s : reservation.getServices()) {
            serviceBreakdown.put(s.getType().name(), s.getCost());
            servicesTotal += s.getCost();
        }

        return new Invoice(
            reservation.getId(),
            reservation.getGuestName(),
            roomTotal,
            servicesTotal,
            serviceBreakdown,
            (int) nights
        );
    }
}
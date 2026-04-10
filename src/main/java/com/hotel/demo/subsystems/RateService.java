package com.hotel.demo.subsystems;

import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.Set;

@Service
public class RateService {

    private static final Set<Integer> HIGH_SEASON_MONTHS = Set.of(6, 7, 8, 12);

    public double calculateTotal(double basePrice, LocalDate checkIn, LocalDate checkOut) {
        long nights = checkOut.toEpochDay() - checkIn.toEpochDay();
        double multiplier = HIGH_SEASON_MONTHS.contains(checkIn.getMonthValue()) ? 1.5 : 1.0;
        return basePrice * multiplier * nights;
    }

    public boolean isHighSeason(LocalDate date) {
        return HIGH_SEASON_MONTHS.contains(date.getMonthValue());
    }
}
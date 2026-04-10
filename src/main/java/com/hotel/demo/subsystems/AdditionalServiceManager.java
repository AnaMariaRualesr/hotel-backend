package com.hotel.demo.subsystems;

import com.hotel.demo.enums.ServiceType;
import com.hotel.demo.model.AdditionalService;
import org.springframework.stereotype.Service;

@Service
public class AdditionalServiceManager {

    public AdditionalService createService(ServiceType type, long numberOfNights) {
        double cost = switch (type) {
            case SPA -> 50.0;
            case BREAKFAST -> 15.0 * numberOfNights;
            case TRANSFER -> 30.0;
        };
        return new AdditionalService(type, cost);
    }
}
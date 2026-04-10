package com.hotel.demo.subsystems;

import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
public class AccessService {

    public String generateDigitalKey() {
        return UUID.randomUUID().toString().toUpperCase();
    }
}
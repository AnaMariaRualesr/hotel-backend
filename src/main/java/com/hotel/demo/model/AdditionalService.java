package com.hotel.demo.model;

import com.hotel.demo.enums.ServiceType;

public class AdditionalService {

    private ServiceType type;
    private double cost;

    public AdditionalService(ServiceType type, double cost) {
        this.type = type;
        this.cost = cost;
    }

    public ServiceType getType() { return type; }
    public double getCost() { return cost; }
}

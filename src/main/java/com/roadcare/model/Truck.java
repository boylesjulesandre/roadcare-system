package com.roadcare.model;

import java.math.BigDecimal;
import java.util.List;

public class Truck extends Vehicle {
    public Truck(long id, long ownerId, String plate, String brand, String model, int year, BigDecimal mileage) {
        super(id, ownerId, plate, brand, model, year, mileage);
    }
    @Override public String getVehicleType() { return "TRUCK"; }
    @Override public List<String> getMaintenanceChecklist() {
        return List.of("Engine and fluid check", "Brake inspection", "Tire inspection", "Suspension inspection", "Lights and signals check");
    }
}

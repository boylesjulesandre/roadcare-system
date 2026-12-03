package com.roadcare.model;

import java.math.BigDecimal;
import java.util.List;

public class Motorcycle extends Vehicle {
    public Motorcycle(long id, long ownerId, String plate, String brand, String model, int year, BigDecimal mileage) {
        super(id, ownerId, plate, brand, model, year, mileage);
    }
    @Override public String getVehicleType() { return "MOTORCYCLE"; }
    @Override public List<String> getMaintenanceChecklist() {
        return List.of("Engine oil check", "Brake inspection", "Tire inspection", "Chain and sprocket inspection", "Lights and signals check");
    }
}

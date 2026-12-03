package com.roadcare.model;

import java.math.BigDecimal;
import java.util.List;

public class SUV extends Vehicle {
    public SUV(long id, long ownerId, String plate, String brand, String model, int year, BigDecimal mileage) {
        super(id, ownerId, plate, brand, model, year, mileage);
    }
    @Override public String getVehicleType() { return "SUV"; }
    @Override public List<String> getMaintenanceChecklist() {
        return List.of("Engine oil and filter check", "Brake inspection", "Tire inspection", "Suspension inspection", "Battery check");
    }
}

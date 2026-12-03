package com.roadcare.model;

import java.math.BigDecimal;
import java.util.List;

public class Car extends Vehicle {
    public Car(long id, long ownerId, String plate, String brand, String model, int year, BigDecimal mileage) {
        super(id, ownerId, plate, brand, model, year, mileage);
    }
    @Override public String getVehicleType() { return "CAR"; }
    @Override public List<String> getMaintenanceChecklist() {
        return List.of("Engine oil and filter check", "Brake inspection", "Tire inspection", "Battery check", "Lights and signals check");
    }
}

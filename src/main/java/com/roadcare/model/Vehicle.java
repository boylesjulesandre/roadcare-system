package com.roadcare.model;

import java.math.BigDecimal;
import java.util.List;

public abstract class Vehicle {
    private long vehicleId;
    private long ownerId;
    private String plateNumber;
    private String brand;
    private String model;
    private int year;
    private BigDecimal currentMileage;

    protected Vehicle(long vehicleId, long ownerId, String plateNumber,
                      String brand, String model, int year, BigDecimal currentMileage) {
        this.vehicleId = vehicleId;
        this.ownerId = ownerId;
        setPlateNumber(plateNumber);
        setBrand(brand);
        setModel(model);
        setYear(year);
        setCurrentMileage(currentMileage);
    }

    public abstract String getVehicleType();

    // These are editable checklist suggestions, not a substitute for the vehicle owner's manual.
    public abstract List<String> getMaintenanceChecklist();

    public long getVehicleId() { return vehicleId; }
    public void setVehicleId(long vehicleId) {
        if (vehicleId < 0) throw new IllegalArgumentException("Vehicle ID cannot be negative.");
        this.vehicleId = vehicleId;
    }

    public long getOwnerId() { return ownerId; }
    public void setOwnerId(long ownerId) {
        if (ownerId <= 0) throw new IllegalArgumentException("Owner ID must be greater than zero.");
        this.ownerId = ownerId;
    }

    public String getPlateNumber() { return plateNumber; }
    public void setPlateNumber(String plateNumber) {
        if (plateNumber == null || plateNumber.isBlank()) {
            throw new IllegalArgumentException("Plate number is required.");
        }
        this.plateNumber = plateNumber.trim().toUpperCase();
    }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = requireText(brand, "Brand"); }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = requireText(model, "Model"); }

    public int getYear() { return year; }
    public void setYear(int year) {
        if (year < 1886 || year > 2200) throw new IllegalArgumentException("Enter a valid vehicle year.");
        this.year = year;
    }

    public BigDecimal getCurrentMileage() { return currentMileage; }
    public void setCurrentMileage(BigDecimal currentMileage) {
        if (currentMileage == null || currentMileage.signum() < 0) {
            throw new IllegalArgumentException("Mileage cannot be negative or empty.");
        }
        this.currentMileage = currentMileage;
    }

    private String requireText(String value, String fieldName) {
        if (value == null || value.isBlank()) throw new IllegalArgumentException(fieldName + " is required.");
        return value.trim();
    }
}

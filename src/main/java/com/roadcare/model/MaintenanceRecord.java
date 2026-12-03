package com.roadcare.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class MaintenanceRecord {

    private long maintenanceId;
    private long vehicleId;
    private Long scheduleId;
    private String serviceName;
    private String description;
    private LocalDate serviceDate;
    private BigDecimal odometerReading;
    private String serviceProvider;
    private BigDecimal cost;
    private LocalDateTime createdAt;

    public MaintenanceRecord() {
    }

    public MaintenanceRecord(long maintenanceId, long vehicleId,
            Long scheduleId, String serviceName, String description,
            LocalDate serviceDate, BigDecimal odometerReading,
            String serviceProvider, BigDecimal cost,
            LocalDateTime createdAt) {

        this.maintenanceId = maintenanceId;
        this.vehicleId = vehicleId;
        this.scheduleId = scheduleId;
        setServiceName(serviceName);
        this.description = description;
        setServiceDate(serviceDate);
        setOdometerReading(odometerReading);
        this.serviceProvider = serviceProvider;
        setCost(cost);
        this.createdAt = createdAt;
    }

    public long getMaintenanceId() {
        return maintenanceId;
    }

    public void setMaintenanceId(long maintenanceId) {
        if (maintenanceId < 0) {
            throw new IllegalArgumentException("Maintenance ID cannot be negative.");
        }
        this.maintenanceId = maintenanceId;
    }

    public long getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(long vehicleId) {
        if (vehicleId <= 0) {
            throw new IllegalArgumentException("Vehicle ID must be greater than zero.");
        }
        this.vehicleId = vehicleId;
    }

    public Long getScheduleId() {
        return scheduleId;
    }

    public void setScheduleId(Long scheduleId) {
        if (scheduleId != null && scheduleId <= 0) {
            throw new IllegalArgumentException("Schedule ID must be greater than zero.");
        }
        this.scheduleId = scheduleId;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        if (serviceName == null || serviceName.isBlank()) {
            throw new IllegalArgumentException("Service name is required.");
        }
        this.serviceName = serviceName.trim();
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getServiceDate() {
        return serviceDate;
    }

    public void setServiceDate(LocalDate serviceDate) {
        if (serviceDate == null) {
            throw new IllegalArgumentException("Service date is required.");
        }
        this.serviceDate = serviceDate;
    }

    public BigDecimal getOdometerReading() {
        return odometerReading;
    }

    public void setOdometerReading(BigDecimal odometerReading) {
        if (odometerReading != null && odometerReading.signum() < 0) {
            throw new IllegalArgumentException("Odometer reading cannot be negative.");
        }
        this.odometerReading = odometerReading;
    }

    public String getServiceProvider() {
        return serviceProvider;
    }

    public void setServiceProvider(String serviceProvider) {
        this.serviceProvider = serviceProvider;
    }

    public BigDecimal getCost() {
        return cost;
    }

    public void setCost(BigDecimal cost) {
        if (cost == null || cost.signum() < 0) {
            throw new IllegalArgumentException("Cost cannot be negative or empty.");
        }
        this.cost = cost;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
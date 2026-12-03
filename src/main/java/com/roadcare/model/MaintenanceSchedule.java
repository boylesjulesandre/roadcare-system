package com.roadcare.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class MaintenanceSchedule {

    private long scheduleId;
    private long vehicleId;
    private String serviceName;
    private Integer intervalDays;
    private BigDecimal intervalKm;
    private LocalDate nextDueDate;
    private BigDecimal nextDueMileage;
    private String status;
    private String notes;
    private LocalDateTime createdAt;

    public MaintenanceSchedule() {
    }

    public MaintenanceSchedule(long scheduleId, long vehicleId,
            String serviceName, Integer intervalDays,
            BigDecimal intervalKm, LocalDate nextDueDate,
            BigDecimal nextDueMileage, String status,
            String notes, LocalDateTime createdAt) {

        this.scheduleId = scheduleId;
        this.vehicleId = vehicleId;
        setServiceName(serviceName);
        setIntervalDays(intervalDays);
        setIntervalKm(intervalKm);
        setNextDueDate(nextDueDate);
        setNextDueMileage(nextDueMileage);
        setStatus(status);
        this.notes = notes;
        this.createdAt = createdAt;
    }

    public long getScheduleId() {
        return scheduleId;
    }

    public void setScheduleId(long scheduleId) {
        if (scheduleId < 0) {
            throw new IllegalArgumentException("Schedule ID cannot be negative.");
        }
        this.scheduleId = scheduleId;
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

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        if (serviceName == null || serviceName.isBlank()) {
            throw new IllegalArgumentException("Service name is required.");
        }
        this.serviceName = serviceName.trim();
    }

    public Integer getIntervalDays() {
        return intervalDays;
    }

    public void setIntervalDays(Integer intervalDays) {
        if (intervalDays != null && intervalDays <= 0) {
            throw new IllegalArgumentException("Interval days must be greater than zero.");
        }
        this.intervalDays = intervalDays;
    }

    public BigDecimal getIntervalKm() {
        return intervalKm;
    }

    public void setIntervalKm(BigDecimal intervalKm) {
        if (intervalKm != null && intervalKm.signum() <= 0) {
            throw new IllegalArgumentException("Interval kilometers must be greater than zero.");
        }
        this.intervalKm = intervalKm;
    }

    public LocalDate getNextDueDate() {
        return nextDueDate;
    }

    public void setNextDueDate(LocalDate nextDueDate) {
        this.nextDueDate = nextDueDate;
    }

    public BigDecimal getNextDueMileage() {
        return nextDueMileage;
    }

    public void setNextDueMileage(BigDecimal nextDueMileage) {
        if (nextDueMileage != null && nextDueMileage.signum() < 0) {
            throw new IllegalArgumentException("Due mileage cannot be negative.");
        }
        this.nextDueMileage = nextDueMileage;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if (status == null || !status.matches("UPCOMING|COMPLETED|CANCELLED")) {
            throw new IllegalArgumentException("Invalid maintenance status.");
        }
        this.status = status;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
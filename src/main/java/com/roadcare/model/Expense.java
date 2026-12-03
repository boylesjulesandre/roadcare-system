package com.roadcare.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class Expense {

    private long expenseId;
    private long vehicleId;
    private String category;
    private BigDecimal amount;
    private LocalDate expenseDate;
    private String description;
    private LocalDateTime createdAt;

    public Expense() {
    }

    public Expense(long expenseId, long vehicleId, String category,
            BigDecimal amount, LocalDate expenseDate,
            String description, LocalDateTime createdAt) {

        this.expenseId = expenseId;
        this.vehicleId = vehicleId;
        setCategory(category);
        setAmount(amount);
        setExpenseDate(expenseDate);
        this.description = description;
        this.createdAt = createdAt;
    }

    public long getExpenseId() {
        return expenseId;
    }

    public void setExpenseId(long expenseId) {
        if (expenseId < 0) {
            throw new IllegalArgumentException("Expense ID cannot be negative.");
        }
        this.expenseId = expenseId;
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

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        if (category == null || !category.matches(
                "FUEL|INSURANCE|REGISTRATION|TOLL|PARKING|OTHER")) {
            throw new IllegalArgumentException("Invalid expense category.");
        }
        this.category = category;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        if (amount == null || amount.signum() < 0) {
            throw new IllegalArgumentException("Amount cannot be negative or empty.");
        }
        this.amount = amount;
    }

    public LocalDate getExpenseDate() {
        return expenseDate;
    }

    public void setExpenseDate(LocalDate expenseDate) {
        if (expenseDate == null) {
            throw new IllegalArgumentException("Expense date is required.");
        }
        this.expenseDate = expenseDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
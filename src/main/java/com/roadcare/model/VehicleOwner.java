package com.roadcare.model;

import java.time.LocalDateTime;

public class VehicleOwner extends User {

    // Default constructor
    public VehicleOwner() {
        super();
        setRole("OWNER");
    }

    // Parameterized constructor
    public VehicleOwner(Long userId, String fullName, String email,
                        String passwordHash, boolean active,
                        LocalDateTime createdAt) {

        super(userId, fullName, email, passwordHash,
              "OWNER", active, createdAt);
    }

    // Vehicle owner-specific method
    public void displayOwnerInfo() {
        System.out.println("Vehicle Owner Information");
        System.out.println("Name: " + getFullName());
        System.out.println("Email: " + getEmail());
        System.out.println("Role: " + getRole());
    }
}
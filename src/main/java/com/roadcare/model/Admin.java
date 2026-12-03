package com.roadcare.model;

import java.time.LocalDateTime;

public class Admin extends User {

    // Default constructor
    public Admin() {
        super();
        setRole("ADMIN");
    }

    // Parameterized constructor
    public Admin(Long userId, String fullName, String email,
                 String passwordHash, boolean active,
                 LocalDateTime createdAt) {

        super(userId, fullName, email, passwordHash,
              "ADMIN", active, createdAt);
    }

    // Admin-specific method
    public void displayAdminInfo() {
        System.out.println("Administrator Information");
        System.out.println("Name: " + getFullName());
        System.out.println("Email: " + getEmail());
        System.out.println("Role: " + getRole());
    }
}
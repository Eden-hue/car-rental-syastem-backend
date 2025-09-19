package com.carrental.CarRentalSystem.Dto;

import com.carrental.CarRentalSystem.entity.Admin;

public class AdminDTO {
    private String username;
    private String email;
    private String password;

    // Constructor to convert from Admin entity
    public AdminDTO(Admin admin) {
        this.username = admin.getUsername();
        this.email = admin.getEmail();
        this.password = admin.getPassword();
    }

    public AdminDTO() {} // default constructor

    // Getters and Setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}

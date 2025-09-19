package com.carrental.CarRentalSystem.Dto;

public class VendorDTO {
    private Long id;
    private String username;
    private String email;
    private String password;
    private String companyName;
    private String contactNumber;
    private boolean isBlocked;

    // Constructors
    public VendorDTO() {}

    public VendorDTO(Long id, String username, String email, String password,
                     String companyName, String contactNumber, boolean isBlocked) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.password = password;
        this.companyName = companyName;
        this.contactNumber = contactNumber;
        this.isBlocked = isBlocked;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }

    public boolean isBlocked() { return isBlocked; }
    public void setBlocked(boolean blocked) { isBlocked = blocked; }
}

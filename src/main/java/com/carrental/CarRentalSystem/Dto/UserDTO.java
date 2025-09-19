package com.carrental.CarRentalSystem.Dto;

import com.carrental.CarRentalSystem.entity.Role;

public class UserDTO {
    private String username;
    private String email;
    private String password;
    private boolean status;
    private String desc;
    private Role role;
    private boolean blocked;
    // Constructors
    public UserDTO() {
    }

    public UserDTO(String username, String email, String password, boolean status, String desc) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.status = status;
        this.desc = desc;
    }

    public UserDTO(String username, String email, String password, boolean status, String desc, Role role, boolean blocked) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.status = status;
        this.desc = desc;
        this.role = role;
        this.blocked = blocked;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public boolean isBlocked() {
        return blocked;
    }

    public void setBlocked(boolean blocked) {
        this.blocked = blocked;
    }

    // Getters and Setters
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }
}

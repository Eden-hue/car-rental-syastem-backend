package com.carrental.CarRentalSystem.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "vendor")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})

@Inheritance(strategy = InheritanceType.JOINED)
public class Vendor extends User {

    // In Vendor.java
    @OneToMany(mappedBy = "vendor", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Car> cars = new ArrayList<>();

    private String companyName;
    private String contactNumber;
      public  Vendor(){
          super();
      }
    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }
    public Vendor(String username, String email, String password, String companyName, String contactNumber) {
        this.setUsername(username);
        this.setEmail(email);
        this.setPassword(password);
        this.companyName = companyName;
        this.contactNumber = contactNumber;
    }

}

package com.carrental.CarRentalSystem.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name = "car")
public class Car {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long carId;
    private String carModel;
    private String carBrand;
    private String carColor;
    private int carYear;
    private double pricePerDay;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vendor_id")
    @JsonIgnore
    private Vendor vendor;

    public Car() {

    }

    public Car(Long carId, String carModel, String carBrand, String carColor, int carYear, double pricePerDay, Vendor vendor) {
        this.carId = carId;
        this.carModel = carModel;
        this.carBrand = carBrand;
        this.carColor = carColor;
        this.carYear = carYear;
        this.pricePerDay = pricePerDay;
        this.vendor = vendor;
    }
}

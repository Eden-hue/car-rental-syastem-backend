package com.carrental.CarRentalSystem.Dto;

import com.carrental.CarRentalSystem.entity.Car;

public class CarDTO {
    private Long id;
    private String carModel;
    private String carBrand;
    private String carColor;
    private int carYear;
    private double pricePerDay;
    private String desc;
    private boolean status;
    public CarDTO() {}

    // ✅ This constructor is required for .map(CarDTO::new) to work
    public CarDTO(Car car) {
        this.id = car.getCarId();
        this.carModel = car.getCarModel();
        this.carBrand = car.getCarBrand();
        this.carColor = car.getCarColor();
        this.carYear = car.getCarYear();
        this.pricePerDay = car.getPricePerDay();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCarModel() {
        return carModel;
    }

    public void setCarModel(String carModel) {
        this.carModel = carModel;
    }

    public String getCarBrand() {
        return carBrand;
    }

    public void setCarBrand(String carBrand) {
        this.carBrand = carBrand;
    }

    public String getCarColor() {
        return carColor;
    }

    public void setCarColor(String carColor) {
        this.carColor = carColor;
    }

    public int getCarYear() {
        return carYear;
    }

    public void setCarYear(int carYear) {
        this.carYear = carYear;
    }

    public double getPricePerDay() {
        return pricePerDay;
    }

    public void setPricePerDay(double pricePerDay) {
        this.pricePerDay = pricePerDay;
    }
}


package com.carrental.CarRentalSystem.service;

import com.carrental.CarRentalSystem.Dto.CarDTO;

import com.carrental.CarRentalSystem.Repository.CarRepository;
import com.carrental.CarRentalSystem.Repository.VendorRepository;

import com.carrental.CarRentalSystem.entity.Car;
import com.carrental.CarRentalSystem.entity.Vendor;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CarService {

    @Autowired
    private CarRepository carRepository;

    @Autowired
    private VendorRepository vendorRepository;

//    // Add a car for a vendor
//    public Optional<Car> addCar(Long vendorId, CarDTO carDto) {
//        Optional<Vendor> vendorOpt = vendorRepository.findById(vendorId);
//        if (vendorOpt.isEmpty()) {
//            return Optional.empty();
//        }
//
//        Vendor vendor = vendorOpt.get();
//
//        Car car = new Car();
//        car.setCarModel(carDto.getCarModel());
//        car.setCarBrand(carDto.getCarBrand());
//        car.setCarColor(carDto.getCarColor());
//        car.setCarYear(carDto.getCarYear());
//        car.setPricePerDay(carDto.getPricePerDay());
//        car.setVendor(vendor);
//
//        Car savedCar = carRepository.save(car);
//        return Optional.of(savedCar);
//    }
//
//    // List all cars by vendor
//    public List<Car> getCarsByVendor(Long vendorId) {
//        return carRepository.findByVendorId(vendorId);
//    }

//    // Update car details for a vendor
//    public Optional<Car> updateCar(Long vendorId,
//                                   Long carId,
//                                   CarDTO carDto) {
//        Optional<Car> carOpt = carRepository.findById(carId);
//        if (carOpt.isPresent()) {
//            Car car = carOpt.get();
//            if (car.getVendor() != null && car.getVendor().getId().equals(vendorId)) {
//
//                // Update fields
//                car.setCarModel(carDto.getCarModel());
//                car.setCarBrand(carDto.getCarBrand());
//                car.setCarColor(carDto.getCarColor());
//                car.setCarYear(carDto.getCarYear());
//                car.setPricePerDay(carDto.getPricePerDay());
//
//                Car updatedCar = carRepository.save(car);
//                return Optional.of(updatedCar);
//            }
//        }
//        return Optional.empty();
//    }
//
//    // Delete a car if it belongs to vendor
//    public boolean deleteCar(Long vendorId, Long carId) {
//        Optional<Car> carOpt = carRepository.findById(carId);
//        if (carOpt.isPresent()) {
//            Car car = carOpt.get();
//            if (car.getVendor() != null && car.getVendor().getId().equals(vendorId)) {
//                carRepository.delete(car);
//                return true;
//            }
//        }
//        return false;
//    }
}

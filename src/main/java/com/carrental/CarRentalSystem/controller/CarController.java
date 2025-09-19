package com.carrental.CarRentalSystem.controller;
import com.carrental.CarRentalSystem.Dto.CarDTO;


import com.carrental.CarRentalSystem.entity.Car;
import com.carrental.CarRentalSystem.service.CarService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@CrossOrigin
@RestController
@RequestMapping("/vendors/{vendorId}/cars")
public class CarController {

    private final CarService carService;

    @Autowired
    public CarController(CarService carService) {
        this.carService = carService;
    }

//    // ✅ Get all cars for a vendor
//    @GetMapping
//    public ResponseEntity<List<CarDTO>> getAllCarsByVendor(@PathVariable Long vendorId) {
//        List<Car> cars = carService.getCarsByVendor(vendorId);
//        List<CarDTO> carDTOs = cars.stream()
//                .map(CarDTO::new)
//                .collect(Collectors.toList());
//        return ResponseEntity.ok(carDTOs);
//    }

//    // ✅ Add a new car for a vendor
//    @PostMapping
//    public ResponseEntity<String> addCar(@PathVariable Long vendorId, @RequestBody CarDTO carDto) {
//        Optional<Car> savedCar = carService.addCar(vendorId, carDto);
//        return savedCar.isPresent()
//                ? ResponseEntity.ok("Car added successfully.")
//                : ResponseEntity.badRequest().body("Failed to add car.");
//    }

//    // ✅ Update a car (only if it belongs to the vendor)
//    @PutMapping("/{carId}")
//    public ResponseEntity<String> updateCar(
//            @PathVariable Long vendorId,
//            @PathVariable Long carId,
//            @RequestBody CarDTO carDto) {
//        Optional<Car> updatedCar = carService.updateCar(vendorId, carId, carDto);
//        return updatedCar.isPresent()
//                ? ResponseEntity.ok("Car updated successfully.")
//                : ResponseEntity.status(404).body("Car not found or not owned by vendor.");
//    }
//
//    // ✅ Delete a car (only if it belongs to the vendor)
//    @DeleteMapping("/{carId}")
//    public ResponseEntity<String> deleteCar(@PathVariable Long vendorId, @PathVariable Long carId) {
//        boolean deleted = carService.deleteCar(vendorId, carId);
//        return deleted
//                ? ResponseEntity.ok("Car deleted successfully.")
//                : ResponseEntity.status(404).body("Car not found or not owned by vendor.");
//    }
}

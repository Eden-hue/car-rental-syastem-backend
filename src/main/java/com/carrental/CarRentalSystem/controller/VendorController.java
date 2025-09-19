package com.carrental.CarRentalSystem.controller;

import com.carrental.CarRentalSystem.Dto.CarDTO;
import com.carrental.CarRentalSystem.Dto.VendorDTO;
import com.carrental.CarRentalSystem.entity.Car;
import com.carrental.CarRentalSystem.service.VendorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@CrossOrigin
@RestController
@RequestMapping("/admin/vendors")
public class VendorController {
    @Autowired
    private VendorService vendorService;

    // Get all vendors
//@GetMapping
//    public ResponseEntity<List<VendorDTO>> getAllVendors() {
//        List<VendorDTO> vendors = vendorService.getAllVendors();
//        return ResponseEntity.ok(vendors);
//    }

    // Get vendor by id
    @GetMapping("/{vendorId}")
    public ResponseEntity<VendorDTO> getVendorById(@PathVariable Long vendorId) {
        Optional<VendorDTO> vendorDTO = vendorService.getVendorById(vendorId);
        return vendorDTO.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
//
//    // Create a new vendor
//    @PostMapping
//    public ResponseEntity<String> createVendor(@RequestBody VendorDTO vendorDTO) {
//        VendorDTO savedVendor = vendorService.saveVendor(vendorDTO);
//        if (savedVendor != null && savedVendor.getId() != null) {
//            return ResponseEntity.ok("Vendor created successfully.");
//        } else {
//            return ResponseEntity.badRequest().body("Failed to create vendor.");
//        }
//    }

    // Update vendor by id
    @PutMapping("/{vendorId}")
    public ResponseEntity<String> updateVendor(@PathVariable Long vendorId, @RequestBody VendorDTO vendorDetails) {
        return vendorService.getVendorById(vendorId)
                .map(existing -> {
                    vendorDetails.setId(vendorId); // Ensure the correct ID is set
                    vendorService.saveVendor(vendorDetails); // Save the updated vendor
                    return ResponseEntity.ok("Vendor updated successfully.");
                })
                .orElseGet(() -> ResponseEntity.status(404).body("Vendor not found."));
    }



//    // ✅ Delete vendor by ID
//    @DeleteMapping("/{vendorId}")
//    public ResponseEntity<String> deleteVendor(@PathVariable Long vendorId) {
//        boolean deleted = vendorService.deleteVendor(vendorId);
//        if (deleted) {
//            return ResponseEntity.ok("Vendor deleted successfully.");
//        } else {
//            return ResponseEntity.status(404).body("Vendor not found.");
//        }
//
//}
    // ✅ Get all cars for a vendor
    @GetMapping("/cars/{vendorId}")
    public ResponseEntity<List<CarDTO>> getAllCarsByVendor(@PathVariable Long vendorId) {
        List<Car> cars = vendorService.getCarsByVendor(vendorId);
        List<CarDTO> carDTOs = cars.stream()
                .map(CarDTO::new)
                .collect(Collectors.toList());
        return ResponseEntity.ok(carDTOs);
    }

    // ✅ Add a new car for a vendor
    @PostMapping
    public ResponseEntity<String> addCar(@PathVariable Long vendorId, @RequestBody CarDTO carDto) {
        Optional<Car> savedCar = vendorService.addCar(vendorId, carDto);
        return savedCar.isPresent()
                ? ResponseEntity.ok("Car added successfully.")
                : ResponseEntity.badRequest().body("Failed to add car.");
    }

    // ✅ Update a car (only if it belongs to the vendor)
    @PutMapping("/{carId}")
    public ResponseEntity<String> updateCar(
            @PathVariable Long vendorId,
            @PathVariable Long carId,
            @RequestBody CarDTO carDto) {
        Optional<Car> updatedCar = vendorService.updateCar(vendorId, carId, carDto);
        return updatedCar.isPresent()
                ? ResponseEntity.ok("Car updated successfully.")
                : ResponseEntity.status(404).body("Car not found or not owned by vendor.");
    }

    // ✅ Delete a car (only if it belongs to the vendor)
    @DeleteMapping("/{carId}")
    public ResponseEntity<String> deleteCar(@PathVariable Long vendorId, @PathVariable Long carId) {
        boolean deleted = vendorService.deleteCar(vendorId, carId);
        return deleted
                ? ResponseEntity.ok("Car deleted successfully.")
                : ResponseEntity.status(404).body("Car not found or not owned by vendor.");
    }
}

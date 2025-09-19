package com.carrental.CarRentalSystem.controller;

import com.carrental.CarRentalSystem.Dto.BookingDTO;
import com.carrental.CarRentalSystem.Dto.CustomerDTO;
import com.carrental.CarRentalSystem.entity.Booking;
import com.carrental.CarRentalSystem.entity.Customer;
import com.carrental.CarRentalSystem.service.BookingService;
import com.carrental.CarRentalSystem.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@CrossOrigin
@RestController
@RequestMapping("/admin/customer")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private BookingService bookingService;


    // Get all customers as DTOs
//    @GetMapping
//    public ResponseEntity<List<CustomerDTO>> getAllCustomers() {
//        List<CustomerDTO> dtos = customerService.getAllCustomers()
//                .stream()
//                .map(customerService::toDTO)
//                .collect(Collectors.toList());
//        return ResponseEntity.ok(dtos);
//    }

    // Get a customer by ID as DTO
    @GetMapping("/{id}")
    public ResponseEntity<CustomerDTO> getCustomerById(@PathVariable Long id) {
        Optional<Customer> customer = customerService.getCustomerById(id);
        return customer
                .map(c -> ResponseEntity.ok(customerService.toDTO(c)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }


    @PostMapping
    public ResponseEntity<String> saveCustomer(  @RequestBody CustomerDTO customerDTO) {
        Customer customer = customerService.fromDTO(customerDTO);
        try {
            customerService.saveCustomer(customer);
            return ResponseEntity.ok("Customer saved successfully.");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Failed to save customer: " + e.getMessage());
        }
    }






    // ✅ Get all bookings
    @GetMapping("/booking")
    public ResponseEntity<?> getAllBookings() {
        try {
            List<BookingDTO> bookings = customerService.getAllBookings();
            return ResponseEntity.ok(bookings);
        } catch (Exception e) {
            e.printStackTrace(); // Or use a proper logger
            return ResponseEntity.status(500).body("Failed to fetch bookings: " + e.getMessage());
        }
    }

    @PostMapping("/booking")
    public ResponseEntity<String> createBooking(@RequestBody BookingDTO bookingDTO) {
        try {
            customerService.createBooking(bookingDTO);
            return ResponseEntity.ok("Booking created successfully.");
        } catch (Exception e) {
            // Log the exception (optional but recommended)
            e.printStackTrace(); // Or use a logger
            return ResponseEntity.status(500).body("Failed to create booking: " + e.getMessage());
        }
    }

    // ✅ Update booking
    @PutMapping("/booking/{id}")
    public ResponseEntity<String> updatingBooking(@PathVariable Long id, @RequestBody Booking updatedBooking) {
        try {
            customerService.updateBooking(id, updatedBooking);
            return ResponseEntity.ok("Booking updated successfully.");
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body("Booking not found.");
        }
    }
    // ✅ Delete booking
    @DeleteMapping("/booking/{id}")
    public ResponseEntity<String> deleteBooking(@PathVariable Long id) {
        try {
           customerService.deleteBooking(id);
            return ResponseEntity.ok("Booking deleted successfully.");
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body("Booking not found.");
        }
    }
}

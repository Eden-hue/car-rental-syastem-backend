package com.carrental.CarRentalSystem.controller;


import com.carrental.CarRentalSystem.Dto.BookingDTO;
import com.carrental.CarRentalSystem.Dto.VendorDTO;
import com.carrental.CarRentalSystem.entity.Booking;
import com.carrental.CarRentalSystem.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/booking")
public class BookingController {

    private final BookingService bookingService;

    @Autowired
    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

//    // ✅ Get all bookings
//    @GetMapping
//    public ResponseEntity<List<BookingDTO>> getAllBookings() {
//        List<BookingDTO> bookings = bookingService.getAllBookings();
//        return ResponseEntity.ok(bookings);
//    }


    // ✅ Create new booking
//    @PostMapping
//    public ResponseEntity<String> createBooking(@RequestBody Booking booking) {
//        bookingService.createBooking(booking);
//        return ResponseEntity.ok("Booking created successfully.");
//    }

//    // ✅ Update booking
//    @PutMapping("/{id}")
//    public ResponseEntity<String> updatingBooking(@PathVariable Long id, @RequestBody Booking updatedBooking) {
//        try {
//            bookingService.updateBooking(id, updatedBooking);
//            return ResponseEntity.ok("Booking updated successfully.");
//        } catch (RuntimeException e) {
//            return ResponseEntity.status(404).body("Booking not found.");
//        }
//    }

//    // ✅ Delete booking
//    @DeleteMapping("/{id}")
//    public ResponseEntity<String> deleteBooking(@PathVariable Long id) {
//        try {
//            bookingService.deleteBooking(id);
//            return ResponseEntity.ok("Booking deleted successfully.");
//        } catch (RuntimeException e) {
//            return ResponseEntity.status(404).body("Booking not found.");
//        }
//    }
}


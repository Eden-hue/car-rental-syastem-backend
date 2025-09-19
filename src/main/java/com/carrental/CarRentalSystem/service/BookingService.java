package com.carrental.CarRentalSystem.service;
import com.carrental.CarRentalSystem.Dto.BookingDTO;

import com.carrental.CarRentalSystem.Repository.BookingRepository;
import com.carrental.CarRentalSystem.entity.Booking;
import com.carrental.CarRentalSystem.entity.BookingStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookingService {

//    private final BookingRepository bookingRepository;
//    @Autowired  // this is optional on constructor but helps clarify
//    public BookingService(BookingRepository bookingRepository) {
//        this.bookingRepository = bookingRepository;
//    }

//    public List<BookingDTO> getAllBookings() {
//        List<Booking> bookings = bookingRepository.findAll();
//        return bookings.stream()
//                .map(this::convertToDTO)
//                .collect(Collectors.toList());
//    }
//
//    private BookingDTO convertToDTO(Booking booking) {
//        System.out.println("Mapping booking with ID: " + booking.getBookingId());
//        return new BookingDTO(
//                booking.getBookingId(),
//                booking.getCarId(),
//                booking.getUserId(),
//                booking.getStartDate(),
//                booking.getEndDate(),
//                booking.getTotalPrice(),
//                booking.getStatus()
//        );
//    }}


//
//    public Booking updateBooking(Long id, Booking updatedBooking) {
//        return bookingRepository.findById(id).map(booking -> {
//            booking.setCarId(booking.getCarId());
//            booking.setUserId(booking.getUserId());
//            booking.setStartDate(booking.getStartDate());
//            booking.setEndDate(booking.getEndDate());
//            booking.setTotalPrice(booking.getTotalPrice());
//            booking.setStatus(booking.getStatus());
//            return bookingRepository.save(booking);
//
//        }).orElseThrow(() -> new RuntimeException("Booking not found with id: " + id));
//    }
//    public void deleteBooking(Long id) {
//        Booking booking = bookingRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Booking not found"));
//        bookingRepository.delete(booking);
//    }
//    public boolean blockBooking(Long bookingId) {
//        return bookingRepository.findById(bookingId).map(booking -> {
//            booking.setStatus(BookingStatus.BLOCKED);
//            bookingRepository.save(booking);
//            return true;
//        }).orElse(false);
//    }
//
//    public boolean unblockBooking(Long bookingId) {
//        return bookingRepository.findById(bookingId).map(booking -> {
//            booking.setStatus(BookingStatus.CONFIRMED); // or PENDING
//            bookingRepository.save(booking);
//            return true;
//        }).orElse(false);
//    }
//
//}
}

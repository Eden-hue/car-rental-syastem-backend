package com.carrental.CarRentalSystem.service;

import com.carrental.CarRentalSystem.Dto.BookingDTO;
import com.carrental.CarRentalSystem.Dto.CustomerDTO;
import com.carrental.CarRentalSystem.Dto.UserDTO;
import com.carrental.CarRentalSystem.Repository.BookingRepository;
import com.carrental.CarRentalSystem.Repository.CustomerRepository;
import com.carrental.CarRentalSystem.entity.Booking;
import com.carrental.CarRentalSystem.entity.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CustomerService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private CustomerRepository customerRepository;

    // Convert DTO to Entity
    public Customer fromDTO(CustomerDTO dto) {
        Customer customer = new Customer();
        customer.setId(dto.getId());
        customer.setUsername(dto.getUsername());
        customer.setEmail(dto.getEmail());

        customer.setBlocked(dto.isBlocked());
        customer.setPhoneNumber(dto.getPhoneNumber());
        customer.setDriversLicense(dto.getDriversLicense());
        return customer;
    }

    // Convert Entity to DTO
    public CustomerDTO toDTO(Customer customer) {
        CustomerDTO dto = new CustomerDTO();
        dto.setId(customer.getId());
        dto.setUsername(customer.getUsername());
        dto.setEmail(customer.getEmail());

        dto.setBlocked(customer.isBlocked());
        dto.setPhoneNumber(customer.getPhoneNumber());
        dto.setDriversLicense(customer.getDriversLicense());
        return dto;
    }

    // Save or update customer
    public UserDTO saveCustomer(Customer customer) {
        UserDTO userDTO= new UserDTO();
        userDTO.setDesc("Successfully saved");
        userDTO.setStatus(true);
        customerRepository.save(customer);
        return userDTO;
    }

//    // Get all customers
//    public List<Customer> getAllCustomers() {
//        return customerRepository.findAll();
//    }

    // Get a customer by ID
    public Optional<Customer> getCustomerById(Long id) {
        return customerRepository.findById(id);
    }

    // Delete a customer
    public boolean deleteCustomer(Long id) {
        Optional<Customer> customer = customerRepository.findById(id);
        if (customer.isPresent()) {
            customerRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Booking createBooking(BookingDTO bookingDTO) {
        Booking booking = new Booking();
        booking.setCarId(bookingDTO.getCarId());
        booking.setUserId(bookingDTO.getUserId());
        booking.setStartDate(bookingDTO.getStartDate());
        booking.setEndDate(bookingDTO.getEndDate());
        booking.setTotalPrice(bookingDTO.getTotalPrice());
        booking.setStatus(bookingDTO.getStatus());

        return bookingRepository.save(booking);
    }

    public Booking updateBooking(Long id, Booking updatedBooking) {
        return bookingRepository.findById(id).map(existing -> {
            existing.setCarId(updatedBooking.getCarId());
            existing.setUserId(updatedBooking.getUserId());
            existing.setStartDate(updatedBooking.getStartDate());
            existing.setEndDate(updatedBooking.getEndDate());
            existing.setTotalPrice(updatedBooking.getTotalPrice());
            existing.setStatus(updatedBooking.getStatus());
            return bookingRepository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Booking not found with id: " + id));
    }

    public void deleteBooking(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
        bookingRepository.delete(booking);
    }
    public List<BookingDTO> getAllBookings() {
        List<Booking> bookings = bookingRepository.findAll();
        return bookings.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private BookingDTO convertToDTO(Booking booking) {
        System.out.println("Mapping booking with ID: " + booking.getBookingId());
        return new BookingDTO(
                booking.getBookingId(),
                booking.getCarId(),
                booking.getUserId(),
                booking.getStartDate(),
                booking.getEndDate(),
                booking.getTotalPrice(),
                booking.getStatus()
        );
    }}



package com.carrental.CarRentalSystem.Dto;

import com.carrental.CarRentalSystem.entity.BookingStatus;

public class BookingDTO {
    private Long bookingId; // <-- Add this
    private Long carId;
    private Long userId;
    private String startDate;
    private String endDate;
    private String totalPrice;
    private BookingStatus status;

    // Constructor
    public BookingDTO(Long bookingId, Long carId, Long userId, String startDate, String endDate, String totalPrice, BookingStatus status) {
        this.bookingId = bookingId;
        this.carId = carId;
        this.userId = userId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalPrice = totalPrice;
        this.status = status;
    }


    // Getters and setters
    public Long getBookingId() { return bookingId; }
    public void setBookingId(Long bookingId) { this.bookingId = bookingId; }

    public Long getCarId() { return carId; }
    public void setCarId(Long carId) { this.carId = carId; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getStartDate() { return startDate; }
    public void setStartDate(String startDate) { this.startDate = startDate; }

    public String getEndDate() { return endDate; }
    public void setEndDate(String endDate) { this.endDate = endDate; }

    public String getTotalPrice() { return totalPrice; }
    public void setTotalPrice(String totalPrice) { this.totalPrice = totalPrice; }

    public BookingStatus getStatus() { return status; }
    public void setStatus(BookingStatus status) { this.status = status; }
}

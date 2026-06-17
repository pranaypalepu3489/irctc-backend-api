package com.irctc.irctc_api.controller;

import com.irctc.irctc_api.entity.Booking;
import com.irctc.irctc_api.service.BookingService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
@RestController
public class BookingController {

    private final BookingService bookingService;

    public BookingController(
            BookingService bookingService) {

        this.bookingService = bookingService;
    }

    @PostMapping("/bookings")
    public Booking bookTicket(
            @RequestBody Booking booking) {

        return bookingService.bookTicket(
                booking);
    }
    @PutMapping("/bookings/cancel/{bookingId}")
    public Booking cancelBooking(
            @PathVariable int bookingId) {

        return bookingService
                .cancelBooking(bookingId);
    }
}
package com.optiroute.order.controller;

import com.optiroute.order.dto.BookingRequest;
import com.optiroute.order.entity.Booking;
import com.optiroute.order.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletRequest;

import java.util.List;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    // Helper to get email from Gateway Header
    private String getCurrentUserEmail(HttpServletRequest request) {
        String email = request.getHeader("X-Email");
        if (email == null) {
            // fallback generic error
            throw new RuntimeException("Missing X-Email header from API Gateway");
        }
        return email;
    }

    @PostMapping("/create")
    public ResponseEntity<?> createBooking(HttpServletRequest requestHeader, @RequestBody BookingRequest request) {
        try {
            String email = getCurrentUserEmail(requestHeader);
            Booking booking = bookingService.createBooking(email, request);
            return ResponseEntity.ok(booking);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error creating booking: " + e.getMessage());
        }
    }

    @GetMapping("/my-bookings")
    public ResponseEntity<?> getUserBookings(HttpServletRequest requestHeader) {
        try {
            String email = getCurrentUserEmail(requestHeader);
            List<Booking> bookings = bookingService.getUserBookings(email);
            return ResponseEntity.ok(bookings);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching bookings: " + e.getMessage());
        }
    }
}

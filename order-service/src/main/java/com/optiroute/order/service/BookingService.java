package com.optiroute.order.service;

import com.optiroute.order.dto.BookingRequest;
import com.optiroute.order.dto.RouteDto;
import com.optiroute.order.dto.RouteStopDto;
import com.optiroute.order.entity.Booking;
import com.optiroute.order.repository.BookingRepository;
import com.optiroute.order.client.RouteServiceClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private RouteServiceClient routeServiceClient;

    @Transactional
    public Booking createBooking(String userEmail, BookingRequest request) {
        RouteDto route = routeServiceClient.getRouteById(request.getRouteId());
        if (route == null) {
            throw new RuntimeException("Route not found: " + request.getRouteId());
        }

        int startOrder = 0;
        int endOrder = 1;

        String fromCity = request.getFromCity() != null ? request.getFromCity() : route.getFromLocation().getName();
        String toCity = request.getToCity() != null ? request.getToCity() : route.getToLocation().getName();

        if (route.getStops() != null && !route.getStops().isEmpty()) {
            Integer sOrder = null;
            Integer eOrder = null;
            int maxOrder = 0;

            for (RouteStopDto stop : route.getStops()) {
                if (stop.getStopOrder() > maxOrder)
                    maxOrder = stop.getStopOrder();

                if (stop.getLocation().getName().equalsIgnoreCase(fromCity)) {
                    sOrder = stop.getStopOrder();
                }
                if (stop.getLocation().getName().equalsIgnoreCase(toCity)) {
                    eOrder = stop.getStopOrder();
                }
            }

            if (sOrder != null && eOrder != null) {
                startOrder = sOrder;
                endOrder = eOrder;
            } else {
                if (startOrder == 0 && endOrder == 1 && route.getStops().size() > 0) {
                    endOrder = maxOrder;
                }
            }
        }

        if (startOrder >= endOrder) {
            throw new RuntimeException("Invalid route segment: Start order must be before end order.");
        }

        List<Booking> existingBookings = bookingRepository
                .findByDirectRouteIdAndStatusAndJourneyDate(route.getId(), "CONFIRMED", request.getJourneyDate());

        for (int k = startOrder; k < endOrder; k++) {
            final int segmentIndex = k;
            long occupied = existingBookings.stream().filter(b -> {
                int bStart = b.getFromStopOrder() != null ? b.getFromStopOrder() : 0;
                int bEnd = b.getToStopOrder() != null ? b.getToStopOrder() : 1;
                return bStart <= segmentIndex && bEnd > segmentIndex;
            }).count();

            if (occupied >= route.getCapacity()) {
                throw new RuntimeException("Capacity exceeded for segment: " + segmentIndex);
            }
        }

        Booking booking = Booking.builder()
                .userEmail(userEmail)
                .directRouteId(route.getId())
                .fromCity(fromCity)
                .toCity(toCity)
                .journeyDate(request.getJourneyDate())
                .transportType(route.getTransportType())
                .cost(route.getCost())
                .durationMinutes(route.getDurationMinutes())
                .operator(route.getOperator())
                .status("CONFIRMED")
                .bookingTime(LocalDateTime.now())
                .fromStopOrder(startOrder)
                .toStopOrder(endOrder)
                .build();

        return bookingRepository.save(booking);
    }

    public List<Booking> getUserBookings(String userEmail) {
        return bookingRepository.findByUserEmailOrderByBookingTimeDesc(userEmail);
    }
}

package com.optiroute.order.repository;

import com.optiroute.order.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.time.LocalDate;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByUserEmailOrderByBookingTimeDesc(String userEmail);

    List<Booking> findByDirectRouteIdAndStatusAndJourneyDate(Long directRouteId, String status, LocalDate journeyDate);
}

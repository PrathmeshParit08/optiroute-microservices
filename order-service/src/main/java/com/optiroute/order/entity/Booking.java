package com.optiroute.order.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_email", nullable = false)
    private String userEmail;

    @Column(name = "direct_route_id", nullable = false)
    private Long directRouteId;

    private String fromCity;
    private String toCity;

    @Column(name = "from_stop_order")
    private Integer fromStopOrder;

    @Column(name = "to_stop_order")
    private Integer toStopOrder;

    private LocalDate journeyDate;
    private String transportType;
    private Double cost;
    private Integer durationMinutes;
    private String operator;

    private String status; // "CONFIRMED", "CANCELLED"

    private LocalDateTime bookingTime;
}

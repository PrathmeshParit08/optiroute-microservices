package com.optiroute.order.dto;

import lombok.Data;
import java.util.List;

@Data
public class RouteDto {
    private Long id;
    private String transportType;
    private Integer durationMinutes;
    private Double cost;
    private String operator;
    private Integer capacity;
    private LocationDto fromLocation;
    private LocationDto toLocation;
    private List<RouteStopDto> stops;
}

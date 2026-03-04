package com.optiroute.order.dto;

import lombok.Data;

@Data
public class RouteStopDto {
    private Long id;
    private LocationDto location;
    private Integer stopOrder;
}

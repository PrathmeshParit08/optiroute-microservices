package com.optiroute.order.client;

import com.optiroute.order.dto.RouteDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "route-service")
public interface RouteServiceClient {

    @GetMapping("/routes/{id}")
    RouteDto getRouteById(@PathVariable("id") Long id);
}

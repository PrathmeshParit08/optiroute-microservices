package com.optiroute.route.controller;

import com.optiroute.route.entity.DirectRoute;
import com.optiroute.route.dto.AddStopRequest;
import com.optiroute.route.service.RouteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/admin/routes")
public class AdminRouteController {

    @Autowired
    private RouteService routeService;

    @GetMapping
    public ResponseEntity<List<DirectRoute>> getRoutes(@RequestParam(required = false) String date) {
        List<DirectRoute> routes = routeService.getAllRoutes();
        if (date != null) {
            LocalDate filterDate = LocalDate.parse(date);
            routes = routes.stream()
                    .filter(r -> r.getDate() != null && r.getDate().isEqual(filterDate))
                    .collect(Collectors.toList());
        }
        return ResponseEntity.ok(routes);
    }

    @PostMapping
    public ResponseEntity<DirectRoute> addRoute(@RequestBody DirectRoute route) {
        return ResponseEntity.ok(routeService.addRoute(route));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteRoute(@PathVariable Long id) {
        routeService.deleteRoute(id);
        return ResponseEntity.ok("Route deleted successfully");
    }

    @PutMapping("/{id}/operator")
    public ResponseEntity<DirectRoute> assignOperator(@PathVariable Long id, @RequestBody Map<String, String> body) {
        String operator = body.get("operator");
        return ResponseEntity.ok(routeService.assignOperator(id, operator));
    }

    @PostMapping("/{id}/stops")
    public ResponseEntity<?> addStop(@PathVariable Long id, @RequestBody AddStopRequest request) {
        try {
            routeService.addStopToRoute(id, request.getLocationName(), request.getLat(), request.getLon(),
                    request.getOrder(), request.getDistKm(), request.getTimeMins());
            return ResponseEntity.ok("Stop added successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error adding stop: " + e.getMessage());
        }
    }
}

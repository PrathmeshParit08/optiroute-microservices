package com.optiroute.route.controller;

import com.optiroute.route.service.RouteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/routes")
public class RouteController {

    @Autowired
    private RouteService routeService;

    @GetMapping("/suggest")
    public ResponseEntity<?> suggestRoutes(
            @RequestParam String from,
            @RequestParam String to,
            @RequestParam(defaultValue = "0.5") Double timeWeight,
            @RequestParam(defaultValue = "0.5") Double costWeight) {
        try {
            if (Math.abs((timeWeight + costWeight) - 1.0) > 0.001) {
                return ResponseEntity.badRequest().body("Error: Sum of weights must be 1.0");
            }
            if (timeWeight < 0 || timeWeight > 1 || costWeight < 0 || costWeight > 1) {
                return ResponseEntity.badRequest().body("Error: Weights must be between 0 and 1");
            }

            return ResponseEntity.ok(routeService.getSuggestions(from, to, timeWeight, costWeight));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getRouteById(@PathVariable Long id) {
        try {
            // Re-use admin functionality or standard find
            // Wait, we need routeRepository here. We will just use
            // routeService.getAllRoutes() and filter for now
            // or we add getRouteById to RouteService.
            // We'll add getRouteById to RouteService first.
            return ResponseEntity.ok(routeService.getRouteById(id));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }
}

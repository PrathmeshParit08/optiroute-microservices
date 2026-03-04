package com.optiroute.route.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.optiroute.route.dto.RouteOption;
import com.optiroute.route.dto.RouteSuggestionResponse;
import com.optiroute.route.entity.DirectRoute;
import com.optiroute.route.entity.Location;
import com.optiroute.route.entity.LocationType;
import com.optiroute.route.entity.RouteStop;
import com.optiroute.route.repository.DirectRouteRepository;
import com.optiroute.route.repository.RouteStopRepository;

@Service
public class RouteService {

    @Autowired
    private DirectRouteRepository directRouteRepository;

    @Autowired
    private RouteStopRepository routeStopRepository;

    @Autowired
    private LocationService locationService;

    public RouteSuggestionResponse getSuggestions(
            String fromCity,
            String toCity,
            Double timeWeight,
            Double costWeight) {

        Location fromLocation = locationService.findByNameIgnoreCase(fromCity).orElse(null);
        Location toLocation = locationService.findByNameIgnoreCase(toCity).orElse(null);

        if (fromLocation == null || toLocation == null) {
            return RouteSuggestionResponse.builder()
                    .bestRoute(null)
                    .otherRoutes(List.of())
                    .build();
        }

        List<RouteOption> options = new ArrayList<>();
        List<DirectRoute> allRoutes = directRouteRepository.findAll();

        for (DirectRoute route : allRoutes) {
            RouteStop startStop = null;
            RouteStop endStop = null;

            for (RouteStop stop : route.getStops()) {
                if (stop.getLocation().getId().equals(fromLocation.getId())) {
                    startStop = stop;
                }
                if (stop.getLocation().getId().equals(toLocation.getId())) {
                    endStop = stop;
                }
            }

            if (startStop != null && endStop != null &&
                    startStop.getStopOrder() < endStop.getStopOrder()) {
                options.add(mapToOption(route, startStop, endStop));
            }
        }

        if (options.isEmpty()) {
            return RouteSuggestionResponse.builder()
                    .bestRoute(null)
                    .otherRoutes(List.of())
                    .build();
        }

        normalizeAndScore(options, timeWeight, costWeight);

        RouteOption bestRoute = options.stream()
                .max(Comparator.comparingDouble(RouteOption::getEfficiencyScore))
                .orElse(null);

        options.remove(bestRoute);

        options.sort(
                Comparator.comparingInt(RouteOption::getDurationMinutes)
                        .thenComparingDouble(RouteOption::getCost));

        return RouteSuggestionResponse.builder()
                .bestRoute(bestRoute)
                .otherRoutes(options)
                .build();
    }

    private RouteOption mapToOption(
            DirectRoute route,
            RouteStop startStop,
            RouteStop endStop) {

        double finalCost = route.getCost();
        int finalDuration = route.getDurationMinutes();

        int segmentsTraveled = endStop.getStopOrder() - startStop.getStopOrder();
        int totalSegments = route.getStops().size() - 1;

        if (totalSegments > 0) {
            double ratio = (double) segmentsTraveled / totalSegments;
            finalCost = route.getCost() * ratio;
            finalDuration = (int) (route.getDurationMinutes() * ratio);
        }

        return RouteOption.builder()
                .routeId(route.getId())
                .transportType(route.getTransportType().name())
                .operator(route.getOperator())
                .cost(finalCost)
                .durationMinutes(finalDuration)
                .efficiencyScore(0.0)
                .build();
    }

    private void normalizeAndScore(
            List<RouteOption> options,
            Double timeWeight,
            Double costWeight) {

        double minCost = options.stream().mapToDouble(RouteOption::getCost).min().orElse(0);
        double maxCost = options.stream().mapToDouble(RouteOption::getCost).max().orElse(1);
        double minTime = options.stream().mapToDouble(RouteOption::getDurationMinutes).min().orElse(0);
        double maxTime = options.stream().mapToDouble(RouteOption::getDurationMinutes).max().orElse(1);

        if (maxCost == minCost)
            maxCost++;
        if (maxTime == minTime)
            maxTime++;

        for (RouteOption opt : options) {
            double normCost = (opt.getCost() - minCost) / (maxCost - minCost);
            double normTime = (opt.getDurationMinutes() - minTime) / (maxTime - minTime);

            double score = (timeWeight * normTime) + (costWeight * normCost);
            opt.setEfficiencyScore(score);
        }
    }

    public DirectRoute getRouteById(Long id) {
        return directRouteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Route not found: " + id));
    }

    // Admin methods moved from AdminService
    public List<DirectRoute> getAllRoutes() {
        return directRouteRepository.findAll();
    }

    public DirectRoute addRoute(DirectRoute route) {
        if (route.getFromLocation() != null) {
            String name = route.getFromLocation().getName();
            Long id = route.getFromLocation().getId();
            Location loc = null;
            if (name != null && !name.isEmpty()) {
                loc = locationService.findByNameOrCreate(name);
            } else if (id != null) {
                loc = locationService.findById(id)
                        .orElseThrow(() -> new RuntimeException("From Location ID not found: " + id));
            }
            if (loc != null)
                route.setFromLocation(loc);
        }

        if (route.getToLocation() != null) {
            String name = route.getToLocation().getName();
            Long id = route.getToLocation().getId();
            Location loc = null;
            if (name != null && !name.isEmpty()) {
                loc = locationService.findByNameOrCreate(name);
            } else if (id != null) {
                loc = locationService.findById(id)
                        .orElseThrow(() -> new RuntimeException("To Location ID not found: " + id));
            }
            if (loc != null)
                route.setToLocation(loc);
        }

        return directRouteRepository.save(route);
    }

    public void deleteRoute(Long routeId) {
        directRouteRepository.deleteById(routeId);
    }

    public DirectRoute assignOperator(Long routeId, String operatorName) {
        DirectRoute route = directRouteRepository.findById(routeId)
                .orElseThrow(() -> new RuntimeException("Route not found"));
        route.setOperator(operatorName);
        return directRouteRepository.save(route);
    }

    public void addStopToRoute(Long routeId, String locationName, Double lat, Double lon, Integer order, Double distKm,
            Integer timeMins) {
        DirectRoute route = directRouteRepository.findById(routeId)
                .orElseThrow(() -> new RuntimeException("Route not found: " + routeId));

        Location stopLoc = locationService.findByNameIgnoreCase(locationName)
                .orElseGet(() -> {
                    Location newLoc = new Location();
                    newLoc.setName(locationName);
                    newLoc.setType(LocationType.CITY);
                    newLoc.setLatitude(lat);
                    newLoc.setLongitude(lon);
                    return locationService.save(newLoc);
                });

        if (stopLoc.getLatitude() == null || stopLoc.getLongitude() == null) {
            stopLoc.setLatitude(lat);
            stopLoc.setLongitude(lon);
            locationService.save(stopLoc);
        }

        Location from = route.getFromLocation();
        Location to = route.getToLocation();

        if (from.getLatitude() != null && from.getLongitude() != null &&
                to.getLatitude() != null && to.getLongitude() != null && lat != null && lon != null) {

            double minLat = Math.min(from.getLatitude(), to.getLatitude());
            double maxLat = Math.max(from.getLatitude(), to.getLatitude());
            double minLon = Math.min(from.getLongitude(), to.getLongitude());
            double maxLon = Math.max(from.getLongitude(), to.getLongitude());

            double buffer = 0.5;

            if (lat < minLat - buffer || lat > maxLat + buffer || lon < minLon - buffer || lon > maxLon + buffer) {
                throw new RuntimeException("Stop location is outside the route's geographical bounding region.");
            }
        }

        RouteStop stop = new RouteStop();
        stop.setDirectRoute(route);
        stop.setLocation(stopLoc);
        stop.setStopOrder(order);
        stop.setDistFromStartKm(distKm);
        stop.setTimeFromStartMins(timeMins);

        route.getStops().add(stop);
        directRouteRepository.save(route);
    }
}

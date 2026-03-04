package com.optiroute.route.service;

import com.optiroute.route.entity.Location;
import com.optiroute.route.entity.LocationType;
import com.optiroute.route.repository.LocationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.List;
import java.util.Optional;

@Service
public class LocationService {

    @Autowired
    private LocationRepository locationRepository;

    public Optional<Location> findByNameIgnoreCase(String name) {
        return locationRepository.findByNameIgnoreCase(name);
    }

    public List<Location> findByNameIgnoreCaseContaining(String name) {
        return locationRepository.findByNameIgnoreCaseContaining(name);
    }

    public Location save(Location location) {
        return locationRepository.save(location);
    }

    public synchronized Location findByNameOrCreate(String name) {
        return findByNameIgnoreCase(name)
                .orElseGet(() -> {
                    try {
                        Location newLoc = new Location();
                        newLoc.setName(name);
                        newLoc.setType(LocationType.CITY);
                        return save(newLoc);
                    } catch (DataIntegrityViolationException e) {
                        return findByNameIgnoreCase(name)
                                .orElseThrow(() -> new RuntimeException(
                                        "Unexpected error retrieving location after concurrency conflict"));
                    }
                });
    }

    public Optional<Location> findById(Long id) {
        return locationRepository.findById(id);
    }
}

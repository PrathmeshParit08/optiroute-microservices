package com.optiroute.route.repository;

import com.optiroute.route.entity.DirectRoute;
import com.optiroute.route.entity.Location;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DirectRouteRepository extends JpaRepository<DirectRoute, Long> {
    List<DirectRoute> findByFromLocationAndToLocation(Location fromLocation, Location toLocation);
}

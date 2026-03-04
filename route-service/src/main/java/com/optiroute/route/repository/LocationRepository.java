package com.optiroute.route.repository;

import com.optiroute.route.entity.Location;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;

public interface LocationRepository extends JpaRepository<Location, Long> {
    Optional<Location> findByNameIgnoreCase(String name);

    List<Location> findByNameIgnoreCaseContaining(String name);
}

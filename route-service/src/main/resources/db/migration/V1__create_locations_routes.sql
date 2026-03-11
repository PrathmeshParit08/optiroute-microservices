CREATE TABLE IF NOT EXISTS locations (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE,
    type ENUM('CITY', 'AIRPORT', 'STATION') NOT NULL,
    latitude DOUBLE,
    longitude DOUBLE
);

CREATE TABLE IF NOT EXISTS direct_routes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    from_location_id BIGINT NOT NULL,
    to_location_id BIGINT NOT NULL,
    transport_type ENUM('FLIGHT', 'TRAIN', 'BUS', 'CAB') NOT NULL,
    duration_minutes INT NOT NULL,
    cost DOUBLE NOT NULL,
    operator VARCHAR(255),
    date DATE,
    capacity INT NOT NULL DEFAULT 40,
    CONSTRAINT fk_from_location FOREIGN KEY (from_location_id) REFERENCES locations(id),
    CONSTRAINT fk_to_location FOREIGN KEY (to_location_id) REFERENCES locations(id)
);

CREATE TABLE IF NOT EXISTS route_stops (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    direct_route_id BIGINT NOT NULL,
    location_id BIGINT NOT NULL,
    stop_order INT NOT NULL,
    dist_from_start_km DOUBLE,
    time_from_start_mins INT,
    CONSTRAINT uk_route_stop UNIQUE (direct_route_id, stop_order),
    CONSTRAINT fk_route_stop_route FOREIGN KEY (direct_route_id) REFERENCES direct_routes(id),
    CONSTRAINT fk_route_stop_location FOREIGN KEY (location_id) REFERENCES locations(id)
);

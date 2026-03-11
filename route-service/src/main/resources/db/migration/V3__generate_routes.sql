-- Generates routes from TODAY to next 30 days

CREATE TEMPORARY TABLE tmp_dates (travel_date DATE);

INSERT INTO tmp_dates (travel_date)
WITH RECURSIVE dates AS (
    SELECT CURDATE() AS travel_date
    UNION ALL
    SELECT travel_date + INTERVAL 1 DAY
    FROM dates
    WHERE travel_date < CURDATE() + INTERVAL 29 DAY
)
SELECT travel_date FROM dates;

-- BUS : Standard
INSERT IGNORE INTO direct_routes
(from_location_id, to_location_id, transport_type, duration_minutes, cost, operator, date, capacity)
SELECT
    c1.id,
    c2.id,
    'BUS',
    FLOOR(
        (6371 * acos(
            cos(radians(c1.latitude)) *
            cos(radians(c2.latitude)) *
            cos(radians(c2.longitude) - radians(c1.longitude)) +
            sin(radians(c1.latitude)) *
            sin(radians(c2.latitude))
        )) / 35 * 60
    ),
    FLOOR(
        (6371 * acos(
            cos(radians(c1.latitude)) *
            cos(radians(c2.latitude)) *
            cos(radians(c2.longitude) - radians(c1.longitude)) +
            sin(radians(c1.latitude)) *
            sin(radians(c2.latitude))
        )) * 2.2
    ),
    'MSRTC - Standard',
    d.travel_date,
    40
FROM locations c1
JOIN locations c2 ON c1.id <> c2.id
CROSS JOIN tmp_dates d
WHERE
    c1.type = 'CITY'
    AND c2.type = 'CITY'
    AND c1.latitude IS NOT NULL
    AND c2.latitude IS NOT NULL;



-- BUS : Express
INSERT IGNORE INTO direct_routes
(from_location_id, to_location_id, transport_type, duration_minutes, cost, operator, date, capacity)
SELECT
    c1.id,
    c2.id,
    'BUS',
    FLOOR(
        (6371 * acos(
            cos(radians(c1.latitude)) *
            cos(radians(c2.latitude)) *
            cos(radians(c2.longitude) - radians(c1.longitude)) +
            sin(radians(c1.latitude)) *
            sin(radians(c2.latitude))
        )) / 45 * 60
    ),
    FLOOR(
        (6371 * acos(
            cos(radians(c1.latitude)) *
            cos(radians(c2.latitude)) *
            cos(radians(c2.longitude) - radians(c1.longitude)) +
            sin(radians(c1.latitude)) *
            sin(radians(c2.latitude))
        )) * 3.2
    ),
    'Shivneri - Express',
    d.travel_date,
    40
FROM locations c1
JOIN locations c2 ON c1.id <> c2.id
CROSS JOIN tmp_dates d
WHERE
    c1.type = 'CITY'
    AND c2.type = 'CITY'
    AND c1.latitude IS NOT NULL
    AND c2.latitude IS NOT NULL;



-- FLIGHT
INSERT IGNORE INTO direct_routes
(from_location_id, to_location_id, transport_type, duration_minutes, cost, operator, date, capacity)
SELECT
    a1.id,
    a2.id,
    'FLIGHT',
    FLOOR(
        (6371 * acos(
            cos(radians(a1.latitude)) *
            cos(radians(a2.latitude)) *
            cos(radians(a2.longitude) - radians(a1.longitude)) +
            sin(radians(a1.latitude)) *
            sin(radians(a2.latitude))
        )) / 500 * 60 + 60
    ),
    FLOOR(
        (6371 * acos(
            cos(radians(a1.latitude)) *
            cos(radians(a2.latitude)) *
            cos(radians(a2.longitude) - radians(a1.longitude)) +
            sin(radians(a1.latitude)) *
            sin(radians(a2.latitude))
        )) * 5 + 1500
    ),
    'Indigo',
    d.travel_date,
    180
FROM locations a1
JOIN locations a2 ON a1.id <> a2.id
CROSS JOIN tmp_dates d
WHERE
    a1.type = 'AIRPORT'
    AND a2.type = 'AIRPORT'
    AND a1.latitude IS NOT NULL
    AND a2.latitude IS NOT NULL;



-- TRAIN
INSERT IGNORE INTO direct_routes
(from_location_id, to_location_id, transport_type, duration_minutes, cost, operator, date, capacity)
SELECT
    t1.id,
    t2.id,
    'TRAIN',
    FLOOR(
        (6371 * acos(
            cos(radians(t1.latitude)) *
            cos(radians(t2.latitude)) *
            cos(radians(t2.longitude) - radians(t1.longitude)) +
            sin(radians(t1.latitude)) *
            sin(radians(t2.latitude))
        )) / 60 * 60
    ),
    FLOOR(
        (6371 * acos(
            cos(radians(t1.latitude)) *
            cos(radians(t2.latitude)) *
            cos(radians(t2.longitude) - radians(t1.longitude)) +
            sin(radians(t1.latitude)) *
            sin(radians(t2.latitude))
        )) * 1.5
    ),
    'Indian Railways',
    d.travel_date,
    400
FROM locations t1
JOIN locations t2 ON t1.id <> t2.id
CROSS JOIN tmp_dates d
WHERE
    t1.type = 'STATION'
    AND t2.type = 'STATION'
    AND t1.latitude IS NOT NULL
    AND t2.latitude IS NOT NULL;
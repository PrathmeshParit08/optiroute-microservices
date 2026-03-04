-- Locations Reset
SET FOREIGN_KEY_CHECKS = 0;
TRUNCATE TABLE route_stops;
TRUNCATE TABLE direct_routes;
TRUNCATE TABLE locations;
SET FOREIGN_KEY_CHECKS = 1;

-- 1. Cities (Bus Nodes)
INSERT IGNORE INTO locations (id, name, type, latitude, longitude) VALUES 
(1, 'Pune', 'CITY', 18.5204, 73.8567),
(2, 'Kolhapur', 'CITY', 16.7050, 74.2433),
(3, 'Nashik', 'CITY', 19.9975, 73.7898),
(4, 'Nanded', 'CITY', 19.1383, 77.3210),
(5, 'Aurangabad', 'CITY', 19.8762, 75.3433),
(6, 'Jalgaon', 'CITY', 21.0077, 75.5626),
(7, 'Mumbai', 'CITY', 19.0760, 72.8777),
(8, 'Nagpur', 'CITY', 21.1458, 79.0882),
(9, 'Solapur', 'CITY', 17.6599, 75.9064),
(10, 'Satara', 'CITY', 17.6805, 74.0183),
(11, 'Sangli', 'CITY', 16.8524, 74.5815),
(12, 'Ahmednagar', 'CITY', 19.0952, 74.7496),
(13, 'Akola', 'CITY', 20.7059, 77.0219),
(14, 'Amravati', 'CITY', 20.9320, 77.7523),
(15, 'Latur', 'CITY', 18.4088, 76.5604),
(16, 'Dhule', 'CITY', 20.9042, 74.7749),
(17, 'Chandrapur', 'CITY', 19.9615, 79.2961),
(18, 'Shirdi', 'CITY', 19.7645, 74.4762),
(19, 'Sindhudurg', 'CITY', 16.1156, 73.6698),
(20, 'Thane', 'CITY', 19.1963, 72.9698),
(21, 'Palghar', 'CITY', 19.6970, 72.7664),
(22, 'Ratnagiri', 'CITY', 16.9902, 73.3120),
(23, 'Nandurbar', 'CITY', 21.3667, 74.2467),
(24, 'Jalna', 'CITY', 19.8347, 75.8816),
(25, 'Beed', 'CITY', 18.9891, 75.7601),
(26, 'Dharashiv', 'CITY', 18.1853, 76.0420),
(27, 'Parbhani', 'CITY', 19.2610, 76.7720),
(28, 'Hingoli', 'CITY', 19.7176, 77.1481),
(29, 'Wardha', 'CITY', 20.7453, 78.6022),
(30, 'Buldhana', 'CITY', 20.5305, 76.1824),
(31, 'Washim', 'CITY', 20.1022, 77.1264),
(32, 'Yavatmal', 'CITY', 20.3888, 78.1204),
(33, 'Gadchiroli', 'CITY', 20.1849, 79.9948),
(34, 'Gondia', 'CITY', 21.4624, 80.2210),
(35, 'Bhandara', 'CITY', 21.1684, 79.6468)
ON DUPLICATE KEY UPDATE name=name;

-- 2. Airports
INSERT IGNORE INTO locations (id, name, type, latitude, longitude) VALUES 
(41, 'Pune Airport (PNQ)', 'AIRPORT', 18.5823, 73.9197),
(42, 'Mumbai Airport (BOM)', 'AIRPORT', 19.0902, 72.8628),
(43, 'Nagpur Airport (NAG)', 'AIRPORT', 21.0922, 79.0478),
(44, 'Nashik Airport (ISK)', 'AIRPORT', 20.1192, 73.9056),
(45, 'Nanded Airport (NDC)', 'AIRPORT', 19.1818, 77.3059),
(46, 'Aurangabad Airport (IXU)', 'AIRPORT', 19.8631, 75.3982),
(47, 'Jalgaon Airport (JLG)', 'AIRPORT', 20.9634, 75.6247),
(48, 'Kolhapur Airport (KLH)', 'AIRPORT', 16.6664, 74.2908),
(49, 'Sindhudurg Airport (SDW)', 'AIRPORT', 15.9961, 73.5298),
(50, 'Shirdi Airport (SAG)', 'AIRPORT', 19.6897, 74.3725)
ON DUPLICATE KEY UPDATE name=name;

-- 3. Railway Stations
INSERT IGNORE INTO locations (id, name, type, latitude, longitude) VALUES 
(61, 'Mumbai - CSMT', 'STATION', 18.9408, 72.8358),
(62, 'Mumbai - Bandra Terminus', 'STATION', 19.0627, 72.8410),
(63, 'Mumbai - Andheri', 'STATION', 19.1136, 72.8697),
(64, 'Mumbai - Panvel', 'STATION', 18.9894, 73.1175),
(65, 'Thane - Station', 'STATION', 19.1963, 72.9698),
(66, 'Palghar - Virar', 'STATION', 19.4566, 72.8194),
(67, 'Palghar - Dahanu Road', 'STATION', 19.9912, 72.7664),
(68, 'Raigad - Panvel', 'STATION', 18.9894, 73.1175),
(69, 'Ratnagiri - Station', 'STATION', 16.9902, 73.3120),
(70, 'Ratnagiri - Khed', 'STATION', 17.7231, 73.3896),
(71, 'Sindhudurg - Kudal', 'STATION', 16.0336, 73.6896),
(72, 'Sindhudurg - Sawantwadi Road', 'STATION', 15.8943, 73.8180),
(73, 'Pune - Pune Junction', 'STATION', 18.5284, 73.8743),
(74, 'Satara - Station', 'STATION', 17.6914, 74.0009),
(75, 'Satara - Karad', 'STATION', 17.2777, 74.2003),
(76, 'Sangli - Station', 'STATION', 16.8524, 74.5815),
(77, 'Sangli - Miraj Junction', 'STATION', 16.8284, 74.6467),
(78, 'Kolhapur - SCSMT', 'STATION', 16.7050, 74.2433),
(79, 'Solapur - Station', 'STATION', 17.6599, 75.9064),
(80, 'Nashik - Nashik Road', 'STATION', 19.9535, 73.8398),
(81, 'Nashik - Manmad Junction', 'STATION', 20.2514, 74.4371),
(82, 'Ahmednagar - Station', 'STATION', 19.0952, 74.7496),
(83, 'Jalgaon - Jalgaon Junction', 'STATION', 21.0077, 75.5626),
(84, 'Dhule - Station', 'STATION', 20.9042, 74.7749),
(85, 'Dhule - Chalisgaon Junction', 'STATION', 20.4606, 75.0134),
(86, 'Nandurbar - Station', 'STATION', 21.3667, 74.2467),
(87, 'Aurangabad - Station', 'STATION', 19.8762, 75.3433),
(88, 'Jalna - Station', 'STATION', 19.8347, 75.8816),
(89, 'Beed - Parli Vaijnath', 'STATION', 18.8475, 76.5298),
(90, 'Dharashiv - Osmanabad', 'STATION', 18.1853, 76.0420),
(91, 'Dharashiv - Latur Road', 'STATION', 18.4088, 76.5604),
(92, 'Latur - Station', 'STATION', 18.4088, 76.5604),
(93, 'Nanded - Station', 'STATION', 19.1383, 77.3210),
(94, 'Parbhani - Parbhani Junction', 'STATION', 19.2610, 76.7720),
(95, 'Hingoli - Hingoli Deccan', 'STATION', 19.7176, 77.1481),
(96, 'Nagpur - Nagpur Junction', 'STATION', 21.1458, 79.0882),
(97, 'Wardha - Wardha Junction', 'STATION', 20.7453, 78.6022),
(98, 'Amravati - Station', 'STATION', 20.9320, 77.7523),
(99, 'Amravati - Badnera Junction', 'STATION', 20.8653, 77.7397),
(100, 'Akola - Akola Junction', 'STATION', 20.7059, 77.0219),
(101, 'Buldhana - Malkapur', 'STATION', 20.8860, 76.2084),
(102, 'Washim - Station', 'STATION', 20.1022, 77.1264),
(103, 'Yavatmal - Dhamangaon', 'STATION', 20.7676, 78.1408),
(104, 'Chandrapur - Station', 'STATION', 19.9615, 79.2961),
(105, 'Gadchiroli - Wadsa', 'STATION', 20.6120, 79.9482),
(106, 'Gondia - Gondia Junction', 'STATION', 21.4624, 80.2210),
(107, 'Bhandara - Bhandara Road', 'STATION', 21.1684, 79.6468)
ON DUPLICATE KEY UPDATE name=name;

-- Routes Generation Logic
-- Bus Standard: ~35 km/h, 2.2 Rs/km (Adjusted for road distance/traffic)
INSERT IGNORE INTO direct_routes (from_location_id, to_location_id, transport_type, duration_minutes, cost, operator, date, capacity)
SELECT 
    c1.id, c2.id, 'BUS',
    FLOOR((6371 * acos(cos(radians(c1.latitude)) * cos(radians(c2.latitude)) * cos(radians(c2.longitude) - radians(c1.longitude)) + sin(radians(c1.latitude)) * sin(radians(c2.latitude)))) / 35 * 60) as duration,
    FLOOR((6371 * acos(cos(radians(c1.latitude)) * cos(radians(c2.latitude)) * cos(radians(c2.longitude) - radians(c1.longitude)) + sin(radians(c1.latitude)) * sin(radians(c2.latitude)))) * 2.2) as cost,
    'MSRTC - Standard', '2026-03-05', 40
FROM locations c1 JOIN locations c2 ON c1.id <> c2.id
WHERE c1.type='CITY' AND c2.type='CITY' AND c1.latitude IS NOT NULL AND c2.latitude IS NOT NULL;

-- Bus Express: ~45 km/h, 3.2 Rs/km
INSERT IGNORE INTO direct_routes (from_location_id, to_location_id, transport_type, duration_minutes, cost, operator, date, capacity)
SELECT 
    c1.id, c2.id, 'BUS',
    FLOOR((6371 * acos(cos(radians(c1.latitude)) * cos(radians(c2.latitude)) * cos(radians(c2.longitude) - radians(c1.longitude)) + sin(radians(c1.latitude)) * sin(radians(c2.latitude)))) / 45 * 60) as duration,
    FLOOR((6371 * acos(cos(radians(c1.latitude)) * cos(radians(c2.latitude)) * cos(radians(c2.longitude) - radians(c1.longitude)) + sin(radians(c1.latitude)) * sin(radians(c2.latitude)))) * 3.2) as cost,
    'Shivneri - Express', '2026-03-05', 40
FROM locations c1 JOIN locations c2 ON c1.id <> c2.id
WHERE c1.type='CITY' AND c2.type='CITY' AND c1.latitude IS NOT NULL AND c2.latitude IS NOT NULL;

-- Flight: ~500 km/h, 5 Rs/km + 1500
INSERT IGNORE INTO direct_routes (from_location_id, to_location_id, transport_type, duration_minutes, cost, operator, date, capacity)
SELECT 
    a1.id, a2.id, 'FLIGHT',
    FLOOR((6371 * acos(cos(radians(a1.latitude)) * cos(radians(a2.latitude)) * cos(radians(a2.longitude) - radians(a1.longitude)) + sin(radians(a1.latitude)) * sin(radians(a2.latitude)))) / 500 * 60 + 60) as duration,
    FLOOR((6371 * acos(cos(radians(a1.latitude)) * cos(radians(a2.latitude)) * cos(radians(a2.longitude) - radians(a1.longitude)) + sin(radians(a1.latitude)) * sin(radians(a2.latitude)))) * 5 + 1500) as cost,
    'Indigo', '2026-03-05', 180
FROM locations a1 JOIN locations a2 ON a1.id <> a2.id
WHERE a1.type='AIRPORT' AND a2.type='AIRPORT' AND a1.latitude IS NOT NULL AND a2.latitude IS NOT NULL;

-- Train: ~60 km/h, 1.5 Rs/km (Faster and cheaper than bus)
INSERT IGNORE INTO direct_routes (from_location_id, to_location_id, transport_type, duration_minutes, cost, operator, date, capacity)
SELECT 
    t1.id, t2.id, 'TRAIN',
    FLOOR((6371 * acos(cos(radians(t1.latitude)) * cos(radians(t2.latitude)) * cos(radians(t2.longitude) - radians(t1.longitude)) + sin(radians(t1.latitude)) * sin(radians(t2.latitude)))) / 60 * 60) as duration,
    FLOOR((6371 * acos(cos(radians(t1.latitude)) * cos(radians(t2.latitude)) * cos(radians(t2.longitude) - radians(t1.longitude)) + sin(radians(t1.latitude)) * sin(radians(t2.latitude)))) * 1.5) as cost,
    'Indian Railways', '2026-03-05', 400
FROM locations t1 JOIN locations t2 ON t1.id <> t2.id
WHERE t1.type='STATION' AND t2.type='STATION' AND t1.latitude IS NOT NULL AND t2.latitude IS NOT NULL;

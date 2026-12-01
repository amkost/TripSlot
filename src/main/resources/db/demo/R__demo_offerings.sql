INSERT INTO offering (title, description, category, location, latitude, longitude, price_cents, duration_minutes)
SELECT v.title, v.description, v.category, v.location, v.latitude, v.longitude, v.price_cents, v.duration_minutes
FROM (VALUES
    -- Heraklion
    ('Knossos Palace Small-Group Tour',  'Guided walk through the Minoan palace with a licensed archaeologist.', 'TOUR',    'Heraklion', 35.2979, 25.1631,  4500, 150),
    ('Dia Island Snorkel Cruise',        'Half-day boat trip to Dia island with snorkel gear and lunch on board.', 'BOAT',    'Heraklion', 35.4430, 25.2160,  6500, 300),
    ('Heraklion Old Town Food Walk',     'Tasting tour of the central market, bakeries and a traditional raki bar.', 'TOUR',  'Heraklion', 35.3397, 25.1335,  5500, 180),
    ('Heraklion Port Car Rental',        'Compact car for one day, pickup at the port, full insurance included.', 'VEHICLE', 'Heraklion', 35.3445, 25.1390,  4000, 1440),

    -- Chania
    ('Balos and Gramvousa Day Cruise',   'Full-day cruise from Kissamos to the Balos lagoon and Gramvousa fortress.', 'BOAT', 'Chania',    35.5810, 23.5890,  3500, 540),
    ('Samaria Gorge Guided Hike',        'Guided 16 km hike through the Samaria gorge, transfer included.', 'TOUR',         'Chania',    35.2970, 23.9590,  7000, 600),
    ('Chania Old Harbour Sunset Sail',   'Two-hour sailing trip from the Venetian harbour at sunset.', 'BOAT',              'Chania',    35.5177, 24.0179,  6000, 120),
    ('Chania Quad Bike Rental',          '300cc quad bike for one day, helmets included.', 'VEHICLE',                       'Chania',    35.5138, 24.0180,  4500, 1440),

    -- Rethymno
    ('Arkadi Monastery and Wine Tour',   'Visit to the Arkadi monastery followed by a tasting at a local winery.', 'TOUR',   'Rethymno',  35.3105, 24.6290,  5000, 300),
    ('Preveli Beach Boat Trip',          'Boat trip from Plakias to the palm forest beach of Preveli.', 'BOAT',             'Rethymno',  35.1540, 24.4740,  3000, 240),
    ('Rethymno Scooter Rental',          '125cc scooter for one day, helmet included.', 'VEHICLE',                          'Rethymno',  35.3696, 24.4745,  2500, 1440)
) AS v(title, description, category, location, latitude, longitude, price_cents, duration_minutes)
WHERE NOT EXISTS (
    SELECT 1 FROM offering o WHERE o.title = v.title
);

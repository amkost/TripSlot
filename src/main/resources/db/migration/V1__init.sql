CREATE TABLE app_user (
                          id            BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                          email         VARCHAR(255) NOT NULL UNIQUE,
                          password_hash VARCHAR(255) NOT NULL,
                          full_name     VARCHAR(255) NOT NULL,
                          role          VARCHAR(20)  NOT NULL CHECK (role IN ('CUSTOMER', 'PROVIDER')),
                          created_at    TIMESTAMPTZ  NOT NULL DEFAULT now()
);

CREATE TABLE offering (
    id               BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    provider_id      BIGINT REFERENCES app_user (id),
    title            VARCHAR(100)     NOT NULL,
    description      VARCHAR(2000),
    category         VARCHAR(20)      NOT NULL CHECK (category IN ('TOUR', 'BOAT', 'VEHICLE')),
    location         VARCHAR(100)     NOT NULL,
    latitude         DOUBLE PRECISION NOT NULL CHECK (latitude BETWEEN -90 AND 90),
    longitude        DOUBLE PRECISION NOT NULL CHECK (longitude BETWEEN -180 AND 180),
    price_cents      INTEGER          NOT NULL CHECK (price_cents > 0),
    duration_minutes INTEGER          NOT NULL CHECK (duration_minutes > 0),
    active           BOOLEAN          NOT NULL DEFAULT true,
    created_at       TIMESTAMPTZ      NOT NULL DEFAULT now(),
    updated_at       TIMESTAMPTZ      NOT NULL DEFAULT now()
);

CREATE INDEX idx_offering_location_category ON offering (location, category);
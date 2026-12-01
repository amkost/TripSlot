# Tripslot

A booking API for tours, boat trips and rentals in Crete, built with Java and Spring Boot.

**Live demo:** https://tripslot.onrender.com (opens the Swagger UI)

The demo runs on Render's free plan, so the first request after a while can take about a minute while the server wakes up.

**Status:** offerings with search, filters and pagination are live on PostgreSQL. Authentication, time slots and bookings are next.

## Tech stack

- Java 21, Spring Boot 4
- Spring Data JPA / Hibernate
- PostgreSQL, Flyway for migrations
- Bean Validation, ProblemDetail error responses
- springdoc-openapi (Swagger UI)
- Docker, deployed on Render with a Neon Postgres database

## What it does so far

- CRUD for offerings (tours, boats, vehicles)
- Search with optional filters: location, category, min/max price
- Pagination and sorting on search results
- Deleting an offering deactivates it instead of removing the row
- Validation on input, 400/404 errors returned as ProblemDetail JSON
- Demo data for Heraklion, Chania and Rethymno, loaded with the `demo` profile

## API

| Method | Path | Description |
|---|---|---|
| GET | `/api/ping` | Health check |
| GET | `/api/offerings` | Search offerings. Query params: `location`, `category`, `minPrice`, `maxPrice`, `page`, `size`, `sort` |
| GET | `/api/offerings/{id}` | Get one offering |
| POST | `/api/offerings` | Create an offering |
| PUT | `/api/offerings/{id}` | Update an offering |
| DELETE | `/api/offerings/{id}` | Deactivate an offering |

Example: `GET /api/offerings?location=Chania&category=BOAT&maxPrice=6000&sort=priceCents,asc`

Prices are in cents (`5000` = 50.00 EUR).

## Running locally

Requirements: Java 21+, Docker.

```
docker compose up -d
./mvnw spring-boot:run
```

Then open http://localhost:8080. The database runs in Docker on port 5432, Flyway creates the tables on startup, and the demo data is loaded by default.

Database settings can be overridden with the `DB_URL`, `DB_USERNAME` and `DB_PASSWORD` environment variables.
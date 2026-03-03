# Weather Data Integration Platform

## Overview

This is a Spring Boot web application that integrates with the OpenWeatherMap API to allow users to:

- Track multiple cities
- Fetch current weather data
- Fetch 5-day forecast data
- Store historical weather snapshots
- Manually refresh weather data
- View last synchronization timestamps

The application demonstrates API integration, relational database design, CRUD operations, and data synchronization.

---

## Technologies Used

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database (file-based)
- Maven
- OpenWeatherMap API

---

## Architecture Overview

The application follows a layered architecture:

- **Controller Layer** – Handles HTTP requests
- **Service Layer** – Handles API integration logic
- **Repository Layer** – Manages database operations
- **Entity Layer** – Defines database models

This ensures separation of concerns and maintainability.

---

## Database Design

The application uses a relational database (H2) with the following tables:

### 1. Location

Stores cities tracked by the user.

Fields:
- id (Primary Key)
- name
- favorite (Boolean)
- lastSyncedAt (Timestamp)

### 2. WeatherSnapshot

Stores historical weather data.

Fields:
- id (Primary Key)
- temperature
- humidity
- description
- recordedAt (Timestamp)
- location_id (Foreign Key → Location)

Relationship:
- One Location can have many WeatherSnapshots
- Many WeatherSnapshots belong to one Location

This ensures proper normalization and data integrity.

---

## API Integration

The application integrates with OpenWeatherMap:

### Current Weather Endpoint:
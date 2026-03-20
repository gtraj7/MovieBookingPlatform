# Movie Booking System

## Overview

Backend system for a movie ticket booking platform supporting browsing and booking of shows.

---

## Features

* Browse shows by movie, city, and date
* Book tickets with seat selection
* Discount system:

  * 50% off on 3rd ticket
  * 20% off for afternoon shows
* JWT-based authentication
* Global exception handling

---

## Tech Stack

* Java 17
* Spring Boot 3
* Spring Data JPA
* H2 Database
* Spring Security + JWT

---

## APIs

### Browse Shows (Public)

GET /shows?movieId=1&city=Bangalore&date=2026-03-20

---

### Login

POST /auth/login?username=user&password=password

---

### Book Tickets (Secured)

POST /bookings

Headers:
Authorization: Bearer <token>

Body:
{
"userId": 1,
"showId": 1,
"seats": ["A1", "A2"]
}

---

## Design Highlights

* Layered architecture (Controller → Service → Repository)
* Strategy Pattern for discount logic
* DB-based seat validation
* Stateless authentication using JWT

---

## Assumptions

* Simplified seat model
* Single screen per theatre
* No payment integration (design only)

---

## Improvements

* Redis for distributed locking
* Payment gateway integration
* Microservices architecture
* Caching for performance

---

## How to Run

1. Clone repo
2. Run Spring Boot application
3. Test APIs via Postman

---

## H2 Console

URL: http://localhost:8080/h2-console

Credentials:
- JDBC URL: jdbc:h2:mem:testdb
- Username: sa
- Password: (empty)


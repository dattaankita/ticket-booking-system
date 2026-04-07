# 🎟️ Ticket Booking System

## Overview

This project implements a scalable and concurrency-safe **Ticket Booking System** using **Java, Spring Boot, and JPA**. It simulates real-world booking workflows including seat reservation, booking confirmation, and automatic expiry handling.

The system is designed with a focus on **data consistency, concurrency control, and real-time availability management**, similar to production-grade booking platforms.

---

## Key Features

### 🔹 Event Management

* Create, update, delete, and view events
* Each event contains metadata such as name, location, date, and total seats

### 🔹 Seat Reservation Workflow

* **Hold Seats**: Temporarily reserve seats for 5 minutes using a unique `holdId`
* **Confirm Booking**: Convert a valid hold into a confirmed booking
* **Auto Expiry**: Unconfirmed holds are automatically released after expiration

### 🔹 Booking Management

* View booking details
* Cancel confirmed bookings and release seats

### 🔹 Availability Tracking

* Real-time availability API showing:

    * Total seats
    * Booked seats
    * Held seats
    * Available seats

---

## Technical Highlights

* **Pessimistic Locking** to prevent race conditions during concurrent seat booking
* **Transactional boundaries** to ensure atomic operations
* **Scheduler-based cleanup** for releasing expired holds
* **H2 / MySQL compatible** (runs without external DB setup)
* **Spring Boot + JPA (Hibernate)** for rapid development and ORM

---

## Business logic Implemented

* Prevent overbooking beyond event capacity
* Prevent double booking for the same user and event
* Ensure seat states transition correctly:

    * `AVAILABLE → HELD → BOOKED`
    * `HELD → AVAILABLE` (on expiry)
    * `BOOKED → AVAILABLE` (on cancellation)

---

## Design Considerations

* Designed as a **modular layered architecture** (Controller → Service → Repository)
* Focus on **data consistency over eventual consistency** for critical booking flow
* Optimized for **high concurrency scenarios**
* Extensible for adding caching (Redis) or NoSQL (MongoDB) if needed

---

## How to Run

Uses H2 in-memory database:

```bash
mvn clean install
mvn spring-boot:run
```

---

## API Endpoints

* `POST /api/events` → Create event
* `POST /api/holds` → Hold seats
* `POST /api/bookings/confirm` → Confirm booking
* `POST /api/bookings/{id}/cancel` → Cancel booking
* `GET /api/events/{eventId}/availability` → Check availability

---



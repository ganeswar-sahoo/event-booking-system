# Event Booking System Backend

## Overview

This project is a backend API for an Event Booking System built using Spring Boot and MySQL.

It supports two types of users:

* Event Organizers
* Customers

Organizers can manage events, and customers can browse events and book tickets.

## Tech Stack

* Java
* Spring Boot
* Spring Data JPA
* MySQL
* Maven

## Features

* Create events
* View events
* Book tickets
* Booking confirmation background task
* Event update notification background task

## API Endpoints

### Create Event

POST /events

### Get Events

GET /events

### Update Event

PUT /events/{id}

### Book Ticket

POST /bookings

## Background Tasks

### Booking Confirmation

When a customer books tickets, a background task simulates sending a booking confirmation email.

Example console output:
Booking confirmation email sent for booking id: 1

### Event Update Notification

When an organizer updates an event, the system notifies customers who booked tickets.

Example console output:
Event updated notification sent for event id: 1

## Database Tables

* user
* event
* booking

## How to Run

1. Clone the repository
2. Configure MySQL database
3. Update application.properties
4. Run Spring Boot application

Server runs at:
http://localhost:8080

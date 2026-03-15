package com.eventbooking.controller;

import com.eventbooking.model.Booking;
import com.eventbooking.service.BookingService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    public Booking bookTicket(@RequestParam Long eventId,
                              @RequestParam Long customerId,
                              @RequestParam int ticketCount) {

        return bookingService.bookTicket(eventId, customerId, ticketCount);
    }
}
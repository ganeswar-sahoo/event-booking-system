package com.eventbooking.service;

import org.springframework.stereotype.Service;

import com.eventbooking.async.NotificationService;
import com.eventbooking.model.Booking;
import com.eventbooking.model.Event;
import com.eventbooking.repository.BookingRepository;
import com.eventbooking.repository.EventRepository;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final EventRepository eventRepository;
    private final NotificationService notificationService;

    public BookingService(BookingRepository bookingRepository,
                          EventRepository eventRepository,
                          NotificationService notificationService) {

        this.bookingRepository = bookingRepository;
        this.eventRepository = eventRepository;
        this.notificationService = notificationService;
    }

    public Booking bookTicket(Long eventId, Long customerId, int ticketCount) {

        Event event = eventRepository.findById(eventId).orElseThrow();

        event.setAvailableTickets(event.getAvailableTickets() - ticketCount);

        eventRepository.save(event);

        Booking booking = new Booking();

        booking.setEventId(eventId);
        booking.setCustomerId(customerId);
        booking.setTicketCount(ticketCount);

        Booking savedBooking = bookingRepository.save(booking);

        notificationService.sendBookingConfirmation(savedBooking.getId());

        return savedBooking;
    }
    
    public void notifyEventUpdate(Long eventId) {

        notificationService.sendEventUpdateNotification(eventId);

    }
}
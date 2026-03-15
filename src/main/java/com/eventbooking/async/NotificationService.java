package com.eventbooking.async;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    @Async
    public void sendBookingConfirmation(Long bookingId) {

        System.out.println("Booking confirmation email sent for booking id: " + bookingId);

    }

    @Async
    public void sendEventUpdateNotification(Long eventId) {

        System.out.println("Event updated notification sent for event id: " + eventId);

    }

}
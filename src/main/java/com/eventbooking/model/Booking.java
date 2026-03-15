package com.eventbooking.model;

import jakarta.persistence.*;

@Entity
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long eventId;
    private Long customerId;
    private int ticketCount;

    public Booking() {}

    public Long getId() {
        return id;
    }

    public void setEventId(Long eventId) {
        this.eventId = eventId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public void setTicketCount(int ticketCount) {
        this.ticketCount = ticketCount;
    }

}
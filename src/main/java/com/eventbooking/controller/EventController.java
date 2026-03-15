package com.eventbooking.controller;

import com.eventbooking.async.NotificationService;
import com.eventbooking.model.Event;
import com.eventbooking.repository.EventRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/events")
public class EventController {

    private final EventRepository eventRepository;
    private final NotificationService notificationService;

    public EventController(EventRepository eventRepository,
                           NotificationService notificationService) {
        this.eventRepository = eventRepository;
        this.notificationService = notificationService;
    }

    // Create Event
    @PostMapping
    public Event createEvent(@RequestBody Event event) {
        return eventRepository.save(event);
    }

    // Get All Events
    @GetMapping
    public List<Event> getEvents() {
        return eventRepository.findAll();
    }

    // Update Event (Organizer updates event)
    @PutMapping("/{id}")
    public Event updateEvent(@PathVariable Long id, @RequestBody Event updatedEvent) {

        Event event = eventRepository.findById(id).orElseThrow();

        event.setTitle(updatedEvent.getTitle());
        event.setDescription(updatedEvent.getDescription());
        event.setLocation(updatedEvent.getLocation());
        event.setDate(updatedEvent.getDate());
        event.setTotalTickets(updatedEvent.getTotalTickets());
        event.setAvailableTickets(updatedEvent.getAvailableTickets());
        event.setOrganizerId(updatedEvent.getOrganizerId());

        Event savedEvent = eventRepository.save(event);

        // Background notification
        notificationService.sendEventUpdateNotification(id);

        return savedEvent;
    }
}
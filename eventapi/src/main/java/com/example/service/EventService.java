package com.example.service;

import com.example.model.Event;
import com.example.repository.EventRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EventService {

    private final EventRepository eventRepository;

    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    public List<Event> findAll(String title) {
        if (title == null || title.isBlank()) {
            return eventRepository.findAll();
        }
        return eventRepository.findByTitleContainingIgnoreCase(title.trim());
    }

    public Optional<Event> findById(Long id) {
        return eventRepository.findById(id);
    }

    public Event create(Event input) {
        Event event = new Event(input.getTitle().trim(), input.getLocation().trim());
        return eventRepository.save(event);
    }

    public Optional<Event> update(Long id, Event input) {
        return eventRepository.findById(id).map(existing -> {
            existing.setTitle(input.getTitle().trim());
            existing.setLocation(input.getLocation().trim());
            return eventRepository.save(existing);
        });
    }

    public boolean delete(Long id) {
        if (!eventRepository.existsById(id)) {
            return false;
        }
        eventRepository.deleteById(id);
        return true;
    }
}

package com.smartfactory.event.service;

import com.smartfactory.event.dto.EventRequest;
import com.smartfactory.event.dto.EventResponse;
import com.smartfactory.event.exception.EventNotFoundException;
import com.smartfactory.event.model.Event;
import com.smartfactory.event.repository.EventRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EventService {

    private final EventRepository repository;

    public EventService(EventRepository repository) {
        this.repository = repository;
    }

    public EventResponse create(EventRequest request) {
        Event event = new Event();
        event.setMachineId(request.machineId());
        event.setType(request.type());
        event.setValue(request.value());
        event.setUnit(request.unit());
        event.setMeasuredAt(request.measuredAt() != null ? request.measuredAt() : LocalDateTime.now());
        return toResponse(repository.save(event));
    }

    public List<EventResponse> findAll(Long machineId) {
        List<Event> events = (machineId == null)
                ? repository.findAll()
                : repository.findByMachineId(machineId);
        return events.stream().map(this::toResponse).toList();
    }

    public EventResponse findById(Long id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new EventNotFoundException(id));
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new EventNotFoundException(id);
        }
        repository.deleteById(id);
    }

    private EventResponse toResponse(Event e) {
        return new EventResponse(e.getId(), e.getMachineId(), e.getType(),
                e.getValue(), e.getUnit(), e.getMeasuredAt());
    }
}
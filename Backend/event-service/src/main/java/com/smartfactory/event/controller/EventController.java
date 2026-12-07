package com.smartfactory.event.controller;

import com.smartfactory.event.dto.EventRequest;
import com.smartfactory.event.dto.EventResponse;
import com.smartfactory.event.service.EventService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/events")
public class EventController {

    private final EventService service;

    public EventController(EventService service) {
        this.service = service;
    }

    // 201 + en-tete Location
    @PostMapping
    public ResponseEntity<EventResponse> create(@Valid @RequestBody EventRequest request) {
        EventResponse created = service.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(created.id()).toUri();
        return ResponseEntity.created(location).body(created);
    }

    // GET /api/events  ou  GET /api/events?machineId=3
    @GetMapping
    public List<EventResponse> list(@RequestParam(required = false) Long machineId) {
        return service.findAll(machineId);
    }

    @GetMapping("/{id}")
    public EventResponse get(@PathVariable Long id) {
        return service.findById(id);
    }

    // 204 sans contenu
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
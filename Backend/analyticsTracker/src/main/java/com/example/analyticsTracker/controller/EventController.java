package com.example.analyticsTracker.controller;

import com.example.analyticsTracker.model.event.Event;
import com.example.analyticsTracker.service.processing.EventProcessingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/events")
public class EventController {

    private final EventProcessingService eventProcessingService;

    public EventController(EventProcessingService processingService) {
        this.eventProcessingService = processingService;
    }

    @PostMapping("/ingest")
    public ResponseEntity<String> ingestEvent(@RequestBody Event event) {
        eventProcessingService.process(event);
        return ResponseEntity.ok("Event Received");
    }


}

package com.example.analyticsTracker.service.processing;

import com.example.analyticsTracker.model.event.Event;
import com.example.analyticsTracker.processor.EventProcessor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventProcessingService {

    private final List<EventProcessor> processors;

    public EventProcessingService(List<EventProcessor> processor) {
        this.processors = processor;
    }

    public void process(Event event) {
        for(EventProcessor processor: processors) {
            processor.process(event);
        }
    }
}

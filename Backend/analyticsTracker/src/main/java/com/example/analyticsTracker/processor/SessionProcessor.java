package com.example.analyticsTracker.processor;

import com.example.analyticsTracker.model.event.Event;
import com.example.analyticsTracker.repository.AnalyticsRepository;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SessionProcessor implements EventProcessor{

    private final AnalyticsRepository analyticsRepository;

    public SessionProcessor(AnalyticsRepository analyticsRepository) {
        this.analyticsRepository = analyticsRepository;
    }

    @Override
    public void process(Event event) {
       analyticsRepository.addSession(event.getUserId(), event.getSessionId());

    }
}

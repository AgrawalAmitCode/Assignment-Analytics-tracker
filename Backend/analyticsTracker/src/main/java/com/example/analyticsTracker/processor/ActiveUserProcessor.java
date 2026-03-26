package com.example.analyticsTracker.processor;

import com.example.analyticsTracker.model.event.Event;
import com.example.analyticsTracker.repository.AnalyticsRepository;
import org.springframework.stereotype.Component;

@Component
public class ActiveUserProcessor implements EventProcessor{

    public final AnalyticsRepository analyticsRepository;

    public ActiveUserProcessor(AnalyticsRepository analyticsRepository) {
        this.analyticsRepository = analyticsRepository;
    }

    @Override
    public void process(Event event) {
        analyticsRepository.addActiveUser(event.getUserId());

    }
}

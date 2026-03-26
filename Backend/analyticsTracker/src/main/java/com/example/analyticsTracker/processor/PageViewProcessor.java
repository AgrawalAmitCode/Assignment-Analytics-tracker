package com.example.analyticsTracker.processor;

import com.example.analyticsTracker.model.event.Event;
import com.example.analyticsTracker.repository.AnalyticsRepository;
import org.springframework.stereotype.Component;

@Component
public class PageViewProcessor implements EventProcessor{
    private final AnalyticsRepository analyticsRepository;

    public PageViewProcessor(AnalyticsRepository analyticsRepository) {
        this.analyticsRepository = analyticsRepository;
    }

    @Override
    public void process(Event event) {
        analyticsRepository.incrementPageView(event.getPageUrl());
    }
}

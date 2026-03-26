package com.example.analyticsTracker.processor;

import com.example.analyticsTracker.model.event.Event;

public interface EventProcessor {
    void process(Event event);

}

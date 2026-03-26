package com.example.analyticsTracker.controller;

import com.example.analyticsTracker.repository.AnalyticsRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class ActiveAnalyticsController {

    private final AnalyticsRepository analyticsRepository;

    public ActiveAnalyticsController(AnalyticsRepository analyticsRepository){
        this.analyticsRepository = analyticsRepository;
    }

    @GetMapping("/analytics")
    public Map<String,Object> getActiveUserCount(
            @RequestParam(required = false) String userId,
            @RequestParam(defaultValue = "5") int topLimit
    ) {
        Map<String,Object> response = new HashMap<>();
        response.put("activeUsers", analyticsRepository.getActiveUserCount());
        response.put("topPages", analyticsRepository.getTopPages(topLimit));
        response.put("sessions", analyticsRepository.getSessionCount(userId));
        return response;
    }
}

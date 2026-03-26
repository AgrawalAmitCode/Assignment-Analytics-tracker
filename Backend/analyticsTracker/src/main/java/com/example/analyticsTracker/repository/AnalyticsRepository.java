package com.example.analyticsTracker.repository;

import java.util.Set;

public interface AnalyticsRepository {
    void addActiveUser(String userId);

    Long getActiveUserCount();

    void incrementPageView(String pageUrl);

    Set<String> getTopPages(int limit);

    void addSession(String userId, String sessionId);

    Long getSessionCount(String userId);

    

}

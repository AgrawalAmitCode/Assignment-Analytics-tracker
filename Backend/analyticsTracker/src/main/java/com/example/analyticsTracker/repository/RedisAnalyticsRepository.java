package com.example.analyticsTracker.repository;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Repository;

import java.util.Set;
import java.util.concurrent.TimeUnit;

@Repository
public class RedisAnalyticsRepository implements AnalyticsRepository {

    private final StringRedisTemplate redisTemplate;

    private static final String ACTIVE_USER_KEY = "active_users";
    private static final String PAGE_VIEWS_KEY = "page_views";

    public RedisAnalyticsRepository(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @Override
    public void addActiveUser(String userId) {
        redisTemplate.opsForSet().add(ACTIVE_USER_KEY,userId);
        redisTemplate.expire(ACTIVE_USER_KEY, 5, TimeUnit.MINUTES);
    }

    @Override
    public Long getActiveUserCount() {
        return redisTemplate.opsForSet().size(ACTIVE_USER_KEY);
    }

    @Override
    public void incrementPageView(String pageUrl) {
        redisTemplate.opsForZSet().incrementScore(PAGE_VIEWS_KEY,pageUrl,1);
        redisTemplate.expire(PAGE_VIEWS_KEY,15, TimeUnit.MINUTES);
    }

    @Override
    public Set<String> getTopPages(int limit) {
        return redisTemplate.opsForZSet().reverseRange(PAGE_VIEWS_KEY,0,limit-1);
    }

    @Override
    public void addSession(String userId, String sessionId) {
        String key = "sessions:" + userId;
        redisTemplate.opsForSet().add(key, sessionId);
        redisTemplate.expire(key,5 , TimeUnit.MINUTES);
    }

    @Override
    public Long getSessionCount(String userId) {
        String key = "sessions:" + userId;
        return redisTemplate.opsForSet().size(key);
    }
}

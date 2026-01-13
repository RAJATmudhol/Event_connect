package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Component;

@Component
public class RateLimiter {

    private final Map<Long, List<Long>> userCalls = new ConcurrentHashMap<>();

    public synchronized boolean allow(Long userId) {
        long now = System.currentTimeMillis();
        userCalls.putIfAbsent(userId, new ArrayList<>());

        List<Long> calls = userCalls.get(userId);
        calls.removeIf(t -> now - t > 60000);

        if (calls.size() >= 5) return false;

        calls.add(now);
        return true;
    }
}

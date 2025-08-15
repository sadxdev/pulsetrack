package com.bashverse.pulsetrack.service;

import com.bashverse.pulsetrack.dto.MetricsRequest;
import com.bashverse.pulsetrack.dto.MetricsResponse;
import com.bashverse.pulsetrack.util.TimeUtils;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.LongAdder;

@Service
public class MetricsService {

    private final Map<String, LongAdder> metrics = new ConcurrentHashMap<>();

    public void recordRequest(MetricsRequest request) {
        String key = request.method().toUpperCase() + " " + request.path();
        metrics.computeIfAbsent(key, k -> new LongAdder()).increment();
    }

    public MetricsResponse getMetrics() {
        String mostFrequent = metrics.entrySet()
                .stream()
                .max(Map.Entry.comparingByValue((a, b) -> Long.compare(a.longValue(), b.longValue())))
                .map(Map.Entry::getKey)
                .orElse("N/A");

        long total = metrics.values().stream().mapToLong(LongAdder::longValue).sum();
        Map<String, Long> counts = metrics.entrySet().stream()
                .collect(java.util.stream.Collectors.toMap(Map.Entry::getKey, e -> e.getValue().longValue()));

        return new MetricsResponse(total, mostFrequent, counts);
    }

    @Scheduled(fixedRateString = "#{@appConfig.autoClearMinutes * 60 * 1000}")
    public void clearMetrics() {
        metrics.clear();
        System.out.println("Metrics cleared at " + TimeUtils.now());
    }
}

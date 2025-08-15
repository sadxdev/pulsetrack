package com.bashverse.pulsetrack.dto;

import java.util.Map;

public record MetricsResponse(
        long totalRequests,
        String mostFrequentEndpoint,
        Map<String, Long> endpointCounts
) {}

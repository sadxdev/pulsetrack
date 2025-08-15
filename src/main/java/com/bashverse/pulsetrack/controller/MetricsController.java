package com.bashverse.pulsetrack.controller;

import com.bashverse.pulsetrack.dto.MetricsRequest;
import com.bashverse.pulsetrack.dto.MetricsResponse;
import com.bashverse.pulsetrack.service.MetricsService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/metrics")
public class MetricsController {

    private final MetricsService service;

    public MetricsController(MetricsService service) {
        this.service = service;
    }

    @PostMapping
    public void record(@Valid @RequestBody MetricsRequest request) {
        service.recordRequest(request);
    }

    @GetMapping
    public MetricsResponse get() {
        return service.getMetrics();
    }
}

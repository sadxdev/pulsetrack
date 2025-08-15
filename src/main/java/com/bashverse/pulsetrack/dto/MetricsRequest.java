package com.bashverse.pulsetrack.dto;

import jakarta.validation.constraints.NotBlank;

public record MetricsRequest(
        @NotBlank String method,
        @NotBlank String path
) {}

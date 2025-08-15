package com.bashverse.pulsetrack.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "app.metrics")
public class AppConfig {
    private int autoClearMinutes;

    public int getAutoClearMinutes() {
        return autoClearMinutes;
    }

    public void setAutoClearMinutes(int autoClearMinutes) {
        this.autoClearMinutes = autoClearMinutes;
    }
}

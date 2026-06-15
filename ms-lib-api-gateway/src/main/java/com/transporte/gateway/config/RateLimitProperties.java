package com.transporte.gateway.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "security.rate-limit")
public record RateLimitProperties(
        int capacity,
        long windowSeconds
) {
    public RateLimitProperties {
        if (capacity <= 0) {
            capacity = 80;
        }
        if (windowSeconds <= 0) {
            windowSeconds = 60;
        }
    }
}

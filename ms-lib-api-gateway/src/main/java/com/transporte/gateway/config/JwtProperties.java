package com.transporte.gateway.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "security.jwt")
public record JwtProperties(
        String secret,
        long expirationMinutes
) {
    public JwtProperties {
        if (secret == null || secret.length() < 32) {
            throw new IllegalArgumentException("security.jwt.secret debe tener al menos 32 caracteres para HS256");
        }
        if (expirationMinutes <= 0) {
            expirationMinutes = 120;
        }
    }
}

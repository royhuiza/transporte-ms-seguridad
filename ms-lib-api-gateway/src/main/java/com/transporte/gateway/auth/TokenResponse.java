package com.transporte.gateway.auth;

import java.time.Instant;
import java.util.List;

public record TokenResponse(
        String tokenType,
        String accessToken,
        Instant expiresAt,
        String username,
        List<String> roles
) {
}

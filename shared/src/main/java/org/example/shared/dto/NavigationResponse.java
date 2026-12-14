package org.example.shared.dto;

import java.time.Instant;
import java.util.UUID;

public record NavigationResponse(
        UUID id,
        UUID deviceId,
        UUID rawDataId,
        Instant serverTime,
        Instant deviceTime,
        Double latitude,
        Double longitude,
        Boolean coordsValid,
        String message,
        Instant createdAt
) {
}

package org.example.shared.domain;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public record NavigationModel(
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

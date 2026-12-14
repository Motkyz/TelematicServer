package org.example.shared.dto;

import java.time.Instant;
import java.util.UUID;

public record TransmitterDeviceResponse(
        UUID id,
        UUID transmitterId,
        UUID deviceId,
        Instant createdAt
) {
}

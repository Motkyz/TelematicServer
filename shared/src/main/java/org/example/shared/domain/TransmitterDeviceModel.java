package org.example.shared.domain;

import java.time.Instant;
import java.util.UUID;

public record TransmitterDeviceModel(
        UUID id,
        UUID transmitterId,
        UUID deviceId,
        Instant createdAt
) {
}
package org.example.shared.domain;

import java.time.Instant;
import java.util.UUID;

public record TransmitterPacketModel(
        UUID id,
        UUID transmitterId,
        String data,
        Instant createdAt,
        Boolean isSent
) {
}
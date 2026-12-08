package org.example.shared.domain;

import java.time.Instant;
import java.util.UUID;

public record TransmitterModel(
        UUID id,
        String name,
        UUID userId,
        String host,
        UUID protocolId,
        Boolean state,
        Integer threadsCount,
        Instant createdAt,
        Instant updatedAt,
        Boolean errorIgnoring,
        Boolean coordsCheck
) {
}
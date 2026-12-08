package org.example.shared.domain;

import java.time.Instant;
import java.util.UUID;

public record ReceiverModel(
        UUID id,
        UUID userId,
        String name,
        Integer port,
        UUID protocolId,
        Boolean state,
        Integer timeout,
        Integer threadsCount,
        Instant lastActive,
        Instant createdAt,
        Instant updatedAt
) {
}
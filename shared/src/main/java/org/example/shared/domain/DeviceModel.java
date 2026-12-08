package org.example.shared.domain;

import java.time.Instant;
import java.util.UUID;

public record DeviceModel(
        UUID id,
        String imeiName,
        UUID userId,
        Instant blackDate,
        Instant licenseDate,
        String password,
        Long lastSize,
        String model,
        String remark,
        Boolean state,
        Instant lastActivity,
        byte[] inputMapper,
        Instant createdAt,
        Instant updatedAt
) {
}

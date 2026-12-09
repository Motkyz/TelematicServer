package org.example.shared.dto;

import java.time.Instant;
import java.util.UUID;

public record DeviceResponse(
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

package org.example.shared.dto;

import java.time.Instant;
import java.util.UUID;

public record CreateDeviceRequest(
        String imeiName,
        UUID userId,
        Instant blackDate,
        Instant licenseDate,
        String password,
        String model,
        String remark,
        Boolean state,
        byte[] inputMapper
) {
}

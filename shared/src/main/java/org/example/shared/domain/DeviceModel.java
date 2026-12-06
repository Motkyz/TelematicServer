package org.example.shared.domain;

import java.time.Instant;
import java.util.UUID;

public record DeviceModel(
        UUID id,
        String imeiName,
//        String deviceType,
        UUID userId,
        Instant blackDate,
        Instant licenseDate,
        String password,
//        Instant lastSession,
        Long lastSize,
//        Long lastId,
//        Long uploadId,
//        Long queryId,
//        String comment,
//        String number,
        String model,
        String remark,
        Boolean state,
//        Instant commentTime,
//        Instant checkTime,
//        Instant licenseTime,
//        Instant limitTime,
//        Instant activateTime,
//        Double balance,
        Instant lastActivity,
        byte[] inputMapper,
//        String simCard
        Instant createdAt,
        Instant updatedAt
) {
}

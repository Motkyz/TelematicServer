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
//        String deviceType,
//        Instant lastSession,
//        Long lastId,
//        Long uploadId,
//        Long queryId,
//        String comment,
//        String number,
//        Instant commentTime,
//        Instant checkTime,
//        Instant licenseTime,
//        Instant limitTime,
//        Instant activateTime,
//        Double balance,
//        String simCard
) {
}

package domain;

import java.time.Instant;
import java.util.UUID;

public record DeviceModel(
        UUID id,
        String imeiName,
        String deviceType,
        Long clientId,
        Instant blackDate,
        String password,
        Instant lastSession,
        Long lastSize,
        Long lastId,
        Long uploadId,
        Long queryId,
        String comment,
        String number,
        String model,
        String remark,
        Instant commentTime,
        Instant checkTime,
        Instant licenseTime,
        Instant limitTime,
        Instant activateTime,
        Double balance,
        Instant lastActivity,
        byte[] inputMapper,
        String simCard
) {
}

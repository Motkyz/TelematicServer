package org.example.shared.domain;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public record NavigationModel(
        UUID id,
        UUID deviceId,
        UUID rawDataId,
        Instant serverTime,
        Instant deviceTime,
        Double latitude,
        Double longitude,
//        Double altitude,
//        Double speedKmh,
//        Float direction,
//        Float acceleration,
        Boolean coordsValid,
//        Integer satellitesCount,
//        Integer glonassCount,
//        Double hdop,
//        Double vdop,
//        Float voltage,
//        Long nativeFlags,
//        Long flags,
//        byte[] filter,
//        Integer mileage,
        String message,
//        Map<Integer, List<Long>> generalInputs,
//        byte[][] extraHex
        Instant createdAt
) {
}

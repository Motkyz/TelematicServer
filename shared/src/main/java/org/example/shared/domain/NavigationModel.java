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
        Boolean coordsValid,
        String message,
        Instant createdAt
//        Double altitude,
//        Double speedKmh,
//        Float direction,
//        Float acceleration,
//        Integer satellitesCount,
//        Integer glonassCount,
//        Double hdop,
//        Double vdop,
//        Float voltage,
//        Long nativeFlags,
//        Long flags,
//        byte[] filter,
//        Integer mileage,
//        Map<Integer, List<Long>> generalInputs,
//        byte[][] extraHex
) {
}

package org.example.shared.domain;

import java.util.UUID;

public record DeviceParameterModel(
        UUID id,
        UUID deviceId,
        String parameter,
        String value
) {
}
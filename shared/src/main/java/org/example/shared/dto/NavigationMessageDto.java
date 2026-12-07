package org.example.shared.dto;

import org.example.shared.domain.NavigationModel;

import java.time.Instant;
import java.util.UUID;

public record NavigationMessageDto(
        UUID deviceId,
        UUID rawDataId,
        Instant serverTime,
        Instant deviceTime,
        Double latitude,
        Double longitude,
        Boolean coordsValid,
        String message
) {
    public static NavigationMessageDto toMessage(NavigationModel model) {
        return new NavigationMessageDto(
                model.deviceId(),
                model.rawDataId(),
                model.serverTime(),
                model.deviceTime(),
                model.latitude(),
                model.longitude(),
                model.coordsValid(),
                model.message()
        );
    }

    public static NavigationModel toDomain(NavigationMessageDto message) {
        return new NavigationModel(
                null,
                message.deviceId,
                message.rawDataId,
                message.serverTime,
                message.deviceTime,
                message.latitude,
                message.longitude,
                message.coordsValid,
                message.message,
                null
        );
    }
}

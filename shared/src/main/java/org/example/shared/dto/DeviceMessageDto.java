package org.example.shared.dto;

import org.example.shared.domain.DeviceModel;

import java.time.Instant;
import java.util.UUID;

public record DeviceMessageDto(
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
        byte[] inputMapper
) {
    public static DeviceMessageDto toMessage(DeviceModel model) {
        return new DeviceMessageDto(
                model.imeiName(),
                model.userId(),
                model.blackDate(),
                model.licenseDate(),
                model.password(),
                model.lastSize(),
                model.model(),
                model.remark(),
                model.state(),
                model.lastActivity(),
                model.inputMapper()
        );
    }

    public static DeviceModel toDomain(DeviceMessageDto message) {
        return new DeviceModel(
                null,
                message.imeiName,
                message.userId,
                message.blackDate,
                message.licenseDate,
                message.password,
                message.lastSize,
                message.model,
                message.remark,
                message.state,
                message.lastActivity,
                message.inputMapper,
                null,
                null
        );
    }
}

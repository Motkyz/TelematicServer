package org.example.persistencemodule.infrastructure.outbound.mappers;

import domain.DeviceModel;
import lombok.experimental.UtilityClass;
import org.example.persistencemodule.infrastructure.outbound.entity.DeviceEntity;

@UtilityClass
public class DeviceMapper {

    public static DeviceEntity toEntity(DeviceModel model) {

        return new DeviceEntity();
    }

    public static DeviceModel toDomain(DeviceEntity entity) {

        return new DeviceModel(
                entity.getId(),
                entity.getImeiName()
        );
    }
}

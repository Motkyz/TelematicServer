package org.example.persistencemodule.infrastructure.outbound.mappers;

import org.example.persistencemodule.infrastructure.outbound.entity.DeviceEntity;
import org.example.persistencemodule.infrastructure.outbound.entity.RawNavigationEntity;
import org.example.shared.domain.NavigationModel;
import lombok.experimental.UtilityClass;
import org.example.persistencemodule.infrastructure.outbound.entity.NavigationEntity;

@UtilityClass
public class NavigationMapper {

    public static NavigationEntity toEntity(NavigationModel model, RawNavigationEntity raw, DeviceEntity device) {

        return new NavigationEntity(
                model.id(),
                device,
                raw,
                model.serverTime(),
                model.deviceTime(),
                model.latitude(),
                model.longitude(),
                model.coordsValid(),
                model.message(),
                model.createdAt()
        );
    }

    public static NavigationModel toDomain(NavigationEntity entity) {

        return new NavigationModel(
                entity.getId(),
                entity.getDevice().getId(),
                entity.getRawData().getId(),
                entity.getServerTime(),
                entity.getDeviceTime(),
                entity.getLatitude(),
                entity.getLongitude(),
                entity.getCoordsValid(),
                entity.getMessage(),
                entity.getCreatedAt()
        );
    }
}

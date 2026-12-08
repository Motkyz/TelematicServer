package org.example.persistencemodule.infrastructure.outbound.mappers;

import org.example.persistencemodule.infrastructure.outbound.entity.UserEntity;
import org.example.shared.domain.DeviceModel;
import lombok.experimental.UtilityClass;
import org.example.persistencemodule.infrastructure.outbound.entity.DeviceEntity;

@UtilityClass
public class DeviceMapper {

    public static DeviceEntity toEntity(DeviceModel model, UserEntity user) {

        return new DeviceEntity(
                model.id(),
                model.imeiName(),
                user,
                model.blackDate(),
                model.licenseDate(),
                model.password(),
                model.lastActivity(),
                model.lastSize(),
                model.model(),
                model.remark(),
                model.state(),
                model.inputMapper(),
                model.createdAt(),
                model.updatedAt()
        );
    }

    public static DeviceModel toDomain(DeviceEntity entity) {

        return new DeviceModel(
                entity.getId(),
                entity.getImeiName(),
                entity.getUser().getId(),
                entity.getBlackDate(),
                entity.getLicenseDate(),
                entity.getPassword(),
                entity.getLastSize(),
                entity.getModel(),
                entity.getRemark(),
                entity.getState(),
                entity.getLastActivity(),
                entity.getInputMapper(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}

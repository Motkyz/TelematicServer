package org.example.persistencemodule.infrastructure.outbound.mappers;

import domain.DeviceModel;
import lombok.experimental.UtilityClass;
import org.example.persistencemodule.infrastructure.outbound.entity.DeviceEntity;

@UtilityClass
public class DeviceMapper {

    public static DeviceEntity toEntity(DeviceModel model) {

        return new DeviceEntity(
                model.id(),
                model.imeiName(),
                model.deviceType(),
                model.clientId(),
                model.blackDate(),
                model.password(),
                model.lastSession(),
                model.lastSize(),
                model.lastId(),
                model.uploadId(),
                model.queryId(),
                model.comment(),
                model.number(),
                model.model(),
                model.remark(),
                model.commentTime(),
                model.checkTime(),
                model.licenseTime(),
                model.limitTime(),
                model.activateTime(),
                model.balance(),
                model.lastActivity(),
                model.inputMapper(),
                model.simCard()
        );
    }

    public static DeviceModel toDomain(DeviceEntity entity) {

        return new DeviceModel(
                entity.getId(),
                entity.getImeiName(),
                entity.getDeviceType(),
                entity.getClientId(),
                entity.getBlackDate(),
                entity.getPassword(),
                entity.getLastSession(),
                entity.getLastSize(),
                entity.getLastId(),
                entity.getUploadId(),
                entity.getQueryId(),
                entity.getComment(),
                entity.getNumber(),
                entity.getModel(),
                entity.getRemark(),
                entity.getCommentTime(),
                entity.getCheckTime(),
                entity.getLicenseTime(),
                entity.getLimitTime(),
                entity.getActivateTime(),
                entity.getBalance(),
                entity.getLastActivity(),
                entity.getInputMapper(),
                entity.getSimCard()
        );
    }
}

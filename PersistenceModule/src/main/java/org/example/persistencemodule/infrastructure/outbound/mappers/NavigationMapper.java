package org.example.persistencemodule.infrastructure.outbound.mappers;

import domain.NavigationModel;
import lombok.experimental.UtilityClass;
import org.example.persistencemodule.infrastructure.outbound.entity.NavigationEntity;

@UtilityClass
public class NavigationMapper {

    public static NavigationEntity toEntity(NavigationModel model) {

        return new NavigationEntity(
                model.id(),
                model.deviceId(),
                model.rawDataId(),
                model.serverTime(),
                model.deviceTime(),
                model.latitude(),
                model.longitude(),
                model.altitude(),
                model.speedKmh(),
                model.direction(),
                model.acceleration(),
                model.coordsValid(),
                model.satellitesCount(),
                model.glonassCount(),
                model.hdop(),
                model.vdop(),
                model.voltage(),
                model.nativeFlags(),
                model.flags(),
                model.filter(),
                model.mileage(),
                model.message(),
                model.generalInputs(),
                model.extraHex()
        );
    }

    public static NavigationModel toDomain(NavigationEntity entity) {

        return new NavigationModel(
                entity.getId(),
                entity.getDeviceId(),
                entity.getRawDataId(),
                entity.getServerTime(),
                entity.getDeviceTime(),
                entity.getLatitude(),
                entity.getLongitude(),
                entity.getAltitude(),
                entity.getSpeedKmh(),
                entity.getDirection(),
                entity.getAcceleration(),
                entity.getCoordsValid(),
                entity.getSatellitesCount(),
                entity.getGlonassCount(),
                entity.getHdop(),
                entity.getVdop(),
                entity.getVoltage(),
                entity.getNativeFlags(),
                entity.getFlags(),
                entity.getFilter(),
                entity.getMileage(),
                entity.getMessage(),
                entity.getGeneralInputs(),
                entity.getExtraHex()
        );
    }
}

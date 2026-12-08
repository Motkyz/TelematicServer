package org.example.shared.port.in;

import org.example.shared.domain.TransmitterDeviceModel;

import java.util.List;
import java.util.UUID;

public interface TransmitterDeviceService {
    TransmitterDeviceModel getById(UUID id);

    List<TransmitterDeviceModel> getByTransmitterId(UUID transmitterId);

    List<TransmitterDeviceModel> getByDeviceId(UUID deviceId);

    TransmitterDeviceModel getByTransmitterIdAndDeviceId(UUID transmitterId, UUID deviceId);

    TransmitterDeviceModel create(TransmitterDeviceModel transmitterDevice);

    TransmitterDeviceModel update(UUID id, TransmitterDeviceModel transmitterDevice);

    boolean delete(UUID id);

    boolean deleteByTransmitterIdAndDeviceId(UUID transmitterId, UUID deviceId);

    boolean existsByTransmitterIdAndDeviceId(UUID transmitterId, UUID deviceId);
}

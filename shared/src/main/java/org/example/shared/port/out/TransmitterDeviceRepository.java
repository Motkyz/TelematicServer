package org.example.shared.port.out;

import org.example.shared.domain.TransmitterDeviceModel;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TransmitterDeviceRepository {
    Optional<TransmitterDeviceModel> findById(UUID id);

    List<TransmitterDeviceModel> findByTransmitterId(UUID transmitterId);

    List<TransmitterDeviceModel> findByDeviceId(UUID deviceId);

    Optional<TransmitterDeviceModel> findByTransmitterIdAndDeviceId(
            UUID transmitterId,
            UUID deviceId
    );

    TransmitterDeviceModel save(TransmitterDeviceModel transmitterDevice);

    boolean deleteById(UUID id);

    boolean deleteByTransmitterIdAndDeviceId(
            UUID transmitterId,
            UUID deviceId
    );

    boolean existsByTransmitterIdAndDeviceId(
            UUID transmitterId,
            UUID deviceId
    );

}

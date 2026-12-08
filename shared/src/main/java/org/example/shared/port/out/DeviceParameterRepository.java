package org.example.shared.port.out;

import org.example.shared.domain.DeviceParameterModel;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface DeviceParameterRepository {

    Optional<DeviceParameterModel> findById(UUID id);

    List<DeviceParameterModel> findByDeviceId(UUID deviceId);

    DeviceParameterModel save(DeviceParameterModel parameter);

    boolean deleteById(UUID id);

    boolean deleteByDeviceId(UUID deviceId);
}

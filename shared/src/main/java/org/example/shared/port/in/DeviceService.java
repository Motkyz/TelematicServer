package org.example.shared.port.in;

import org.example.shared.domain.DeviceModel;

import java.util.List;
import java.util.UUID;

public interface DeviceService {
    DeviceModel getById(UUID id);

    DeviceModel getByImeiName(String imeiName);

    List<DeviceModel> getAll();

    List<DeviceModel> getByUserId(UUID userId);

    DeviceModel create(DeviceModel device);

    DeviceModel update(UUID id, DeviceModel device);

    boolean delete(UUID id);

    boolean exists(UUID id);
}

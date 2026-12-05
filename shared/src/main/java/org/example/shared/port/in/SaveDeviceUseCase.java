package org.example.shared.port.in;

import org.example.shared.domain.DeviceModel;

public interface SaveDeviceUseCase {
    DeviceModel save(DeviceModel model);
}

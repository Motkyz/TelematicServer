package org.example.shared.port.out;

import org.example.shared.domain.DeviceModel;

public interface DeviceRepository {

    DeviceModel save(DeviceModel model);
}

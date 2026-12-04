package port.out;

import domain.DeviceModel;

public interface DeviceRepository {

    DeviceModel save(DeviceModel model);
}

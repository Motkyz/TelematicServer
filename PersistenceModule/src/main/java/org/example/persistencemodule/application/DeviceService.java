package org.example.persistencemodule.application;

import domain.DeviceModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import port.in.SaveDeviceUseCase;
import port.out.DeviceRepository;

@Service
public class DeviceService implements SaveDeviceUseCase {

    private final DeviceRepository repository;

    @Autowired
    public DeviceService(DeviceRepository repository) {
        this.repository = repository;
    }

    @Override
    public DeviceModel save(DeviceModel model) {
        return repository.save(model);
    }
}

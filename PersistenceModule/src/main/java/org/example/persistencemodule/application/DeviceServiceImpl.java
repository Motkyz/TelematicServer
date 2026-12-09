package org.example.persistencemodule.application;

import org.example.persistencemodule.infrastructure.outbound.entity.DeviceEntity;
import org.example.shared.domain.DeviceModel;
import org.example.shared.dto.CreateDeviceRequest;
import org.example.shared.port.in.DeviceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.example.shared.port.out.DeviceRepository;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
public class DeviceServiceImpl implements DeviceService {

    private final DeviceRepository repository;

    @Autowired
    public DeviceServiceImpl(DeviceRepository repository) {
        this.repository = repository;
    }

    @Override
    public DeviceModel getById(UUID id) {
        return null;
    }

    @Override
    public DeviceModel getByImeiName(String imeiName) {
        return null;
    }

    @Override
    public List<DeviceModel> getAll() {
        return List.of();
    }

    @Override
    public List<DeviceModel> getByUserId(UUID userId) {
        return List.of();
    }

    @Override
    public DeviceModel create(CreateDeviceRequest device) {
        DeviceModel model = new DeviceModel(
                UUID.randomUUID(),
                device.imeiName(),
                device.userId(),
                device.blackDate(),
                device.licenseDate(),
                device.password(),
                0L,
                device.model(),
                device.remark(),
                device.state(),
                Instant.now(),
                device.inputMapper(),
                Instant.now(),
                Instant.now()
        );

        return repository.save(model);
    }

    @Override
    public DeviceModel update(UUID id, DeviceModel device) {
        return null;
    }

    @Override
    public boolean delete(UUID id) {
        return false;
    }

    @Override
    public boolean exists(UUID id) {
        return false;
    }
}

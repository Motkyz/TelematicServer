package org.example.persistencemodule.application;

import org.example.shared.domain.TransmitterDeviceModel;
import org.example.shared.port.in.TransmitterDeviceService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class TransmitterDeviceServiceImpl implements TransmitterDeviceService {
    @Override
    public TransmitterDeviceModel getById(UUID id) {
        return null;
    }

    @Override
    public List<TransmitterDeviceModel> getByTransmitterId(UUID transmitterId) {
        return List.of();
    }

    @Override
    public List<TransmitterDeviceModel> getByDeviceId(UUID deviceId) {
        return List.of();
    }

    @Override
    public TransmitterDeviceModel getByTransmitterIdAndDeviceId(UUID transmitterId, UUID deviceId) {
        return null;
    }

    @Override
    public TransmitterDeviceModel create(TransmitterDeviceModel transmitterDevice) {
        return null;
    }

    @Override
    public TransmitterDeviceModel update(UUID id, TransmitterDeviceModel transmitterDevice) {
        return null;
    }

    @Override
    public boolean delete(UUID id) {
        return false;
    }

    @Override
    public boolean deleteByTransmitterIdAndDeviceId(UUID transmitterId, UUID deviceId) {
        return false;
    }

    @Override
    public boolean existsByTransmitterIdAndDeviceId(UUID transmitterId, UUID deviceId) {
        return false;
    }
}

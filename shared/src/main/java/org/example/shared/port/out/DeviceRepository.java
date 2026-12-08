package org.example.shared.port.out;

import org.example.shared.domain.DeviceModel;
import org.example.shared.domain.NavigationModel;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface DeviceRepository {

    Optional<DeviceModel> findById(UUID id);

    Optional<DeviceModel> findByImeiName(String imeiName);

    List<DeviceModel> findAll();

    List<DeviceModel> findByUserId(UUID userId);

    DeviceModel save(DeviceModel device);

    boolean deleteById(UUID id);

    boolean existsById(UUID id);
}

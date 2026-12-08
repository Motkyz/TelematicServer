package org.example.shared.port.out;

import org.example.shared.domain.DeviceModel;
import org.example.shared.domain.NavigationModel;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface NavigationRepository {

    Optional<NavigationModel> findById(UUID id);

    List<NavigationModel> findByDeviceId(UUID deviceId);

    List<NavigationModel> findByDeviceIdAndServerTimeBetween(
            UUID deviceId,
            Instant from,
            Instant to
    );

    NavigationModel save(NavigationModel navigation);

    boolean deleteById(UUID id);
}

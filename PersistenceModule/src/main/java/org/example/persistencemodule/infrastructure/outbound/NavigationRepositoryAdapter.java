package org.example.persistencemodule.infrastructure.outbound;

import org.example.persistencemodule.infrastructure.outbound.entity.DeviceEntity;
import org.example.persistencemodule.infrastructure.outbound.entity.RawNavigationEntity;
import org.example.persistencemodule.infrastructure.outbound.repository.JpaDeviceRepository;
import org.example.persistencemodule.infrastructure.outbound.repository.JpaRawNavigationRepository;
import org.example.shared.domain.NavigationModel;
import jakarta.transaction.Transactional;
import lombok.experimental.ExtensionMethod;
import org.example.persistencemodule.infrastructure.outbound.entity.NavigationEntity;
import org.example.persistencemodule.infrastructure.outbound.mappers.NavigationMapper;
import org.example.persistencemodule.infrastructure.outbound.repository.JpaNavigationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.example.shared.port.out.NavigationRepository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@ExtensionMethod(NavigationMapper.class)
public class NavigationRepositoryAdapter implements NavigationRepository {

    private final JpaNavigationRepository repository;
    private final JpaRawNavigationRepository rawRepository;
    private final JpaDeviceRepository deviceRepository;

    @Autowired
    public NavigationRepositoryAdapter(
            JpaNavigationRepository repository,
            JpaRawNavigationRepository rawRepository,
            JpaDeviceRepository deviceRepository
    ) {
        this.repository = repository;
        this.rawRepository = rawRepository;
        this.deviceRepository = deviceRepository;
    }


    @Override
    public Optional<NavigationModel> findById(UUID id) {
        return Optional.empty();
    }

    @Override
    public List<NavigationModel> findByDeviceId(UUID deviceId) {
        return List.of();
    }

    @Override
    public List<NavigationModel> findByDeviceIdAndServerTimeBetween(UUID deviceId, Instant from, Instant to) {
        return List.of();
    }

    @Override
    @Transactional
    public NavigationModel save(NavigationModel model) {

        RawNavigationEntity raw = rawRepository.getReferenceById(model.rawDataId());
        DeviceEntity device = deviceRepository.getReferenceById(model.deviceId());

        NavigationEntity entity = model.toEntity(raw, device);
        NavigationEntity saved = repository.save(entity);
        return saved.toDomain();
    }

    @Override
    public boolean deleteById(UUID id) {
        return false;
    }
}

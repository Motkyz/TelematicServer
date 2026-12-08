package org.example.persistencemodule.infrastructure.outbound;

import org.example.persistencemodule.infrastructure.outbound.entity.UserEntity;
import org.example.persistencemodule.infrastructure.outbound.repository.JpaUserRepository;
import org.example.shared.domain.DeviceModel;
import jakarta.transaction.Transactional;
import lombok.experimental.ExtensionMethod;
import org.example.persistencemodule.infrastructure.outbound.entity.DeviceEntity;
import org.example.persistencemodule.infrastructure.outbound.mappers.DeviceMapper;
import org.example.persistencemodule.infrastructure.outbound.repository.JpaDeviceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.example.shared.port.out.DeviceRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@ExtensionMethod(DeviceMapper.class)
public class DeviceRepositoryAdapter implements DeviceRepository {

    private final JpaDeviceRepository repository;
    private final JpaUserRepository userRepository;

    @Autowired
    public DeviceRepositoryAdapter(
            JpaDeviceRepository repository,
            JpaUserRepository userRepository
    ) {
        this.repository = repository;
        this.userRepository = userRepository;
    }

    @Override
    public Optional<DeviceModel> findById(UUID id) {
        return Optional.empty();
    }

    @Override
    public Optional<DeviceModel> findByImeiName(String imeiName) {
        return Optional.empty();
    }

    @Override
    public List<DeviceModel> findAll() {
        return List.of();
    }

    @Override
    public List<DeviceModel> findByUserId(UUID userId) {
        return List.of();
    }

    @Override
    @Transactional
    public DeviceModel save(DeviceModel model) {

        UserEntity user = userRepository.getReferenceById(model.userId());
        DeviceEntity entity = model.toEntity(user);
        DeviceEntity saved = repository.save(entity);
        return saved.toDomain();
    }

    @Override
    public boolean deleteById(UUID id) {
        return false;
    }

    @Override
    public boolean existsById(UUID id) {
        return false;
    }
}

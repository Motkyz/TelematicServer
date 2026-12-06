package org.example.persistencemodule.infrastructure.outbound;

import org.example.shared.domain.DeviceModel;
import jakarta.transaction.Transactional;
import lombok.experimental.ExtensionMethod;
import org.example.persistencemodule.infrastructure.outbound.entity.DeviceEntity;
import org.example.persistencemodule.infrastructure.outbound.mappers.DeviceMapper;
import org.example.persistencemodule.infrastructure.outbound.repository.JpaDeviceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.example.shared.port.out.DeviceRepository;

@Repository
@ExtensionMethod(DeviceMapper.class)
public class DeviceRepositoryAdapter implements DeviceRepository {

    private final JpaDeviceRepository repository;

    @Autowired
    public DeviceRepositoryAdapter(JpaDeviceRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public DeviceModel save(DeviceModel model) {
        DeviceEntity entity = model.toEntity();
        DeviceEntity saved = repository.save(entity);
        return saved.toDomain();
    }
}

package org.example.persistencemodule.infrastructure.outbound.repository;

import org.example.persistencemodule.infrastructure.outbound.entity.DeviceEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.UUID;

public interface JpaDeviceRepository extends CrudRepository<DeviceEntity, UUID> {
}

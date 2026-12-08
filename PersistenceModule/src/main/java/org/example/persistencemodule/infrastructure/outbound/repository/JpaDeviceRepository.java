package org.example.persistencemodule.infrastructure.outbound.repository;

import org.example.persistencemodule.infrastructure.outbound.entity.DeviceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface JpaDeviceRepository extends JpaRepository<DeviceEntity, UUID> {
}

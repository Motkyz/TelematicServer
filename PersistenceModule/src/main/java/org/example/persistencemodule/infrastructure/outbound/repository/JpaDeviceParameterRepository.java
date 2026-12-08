package org.example.persistencemodule.infrastructure.outbound.repository;

import org.example.persistencemodule.infrastructure.outbound.entity.DeviceParameterEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface JpaDeviceParameterRepository extends JpaRepository<DeviceParameterEntity, UUID> {
}

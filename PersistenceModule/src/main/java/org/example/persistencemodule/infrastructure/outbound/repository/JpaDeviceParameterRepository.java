package org.example.persistencemodule.infrastructure.outbound.repository;

import org.example.shared.domain.DeviceParameterModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface JpaDeviceParameterRepository extends JpaRepository<DeviceParameterModel, UUID> {
}

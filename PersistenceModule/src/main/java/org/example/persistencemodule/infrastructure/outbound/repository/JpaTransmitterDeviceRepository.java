package org.example.persistencemodule.infrastructure.outbound.repository;

import org.example.persistencemodule.infrastructure.outbound.entity.TransmitterDeviceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface JpaTransmitterDeviceRepository extends JpaRepository<TransmitterDeviceEntity, UUID> {
}

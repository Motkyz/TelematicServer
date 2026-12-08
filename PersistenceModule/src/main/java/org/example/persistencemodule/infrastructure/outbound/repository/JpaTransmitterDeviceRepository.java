package org.example.persistencemodule.infrastructure.outbound.repository;

import org.example.shared.domain.TransmitterDeviceModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface JpaTransmitterDeviceRepository extends JpaRepository<TransmitterDeviceModel, UUID> {
}

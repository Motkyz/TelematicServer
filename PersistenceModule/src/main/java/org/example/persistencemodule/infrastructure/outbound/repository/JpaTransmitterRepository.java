package org.example.persistencemodule.infrastructure.outbound.repository;

import org.example.shared.domain.TransmitterModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface JpaTransmitterRepository extends JpaRepository<TransmitterModel, UUID> {
}

package org.example.persistencemodule.infrastructure.outbound.repository;

import org.example.shared.domain.TransmitterPacketModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface JpaTransmitterPacketRepository extends JpaRepository<TransmitterPacketModel, UUID> {
}

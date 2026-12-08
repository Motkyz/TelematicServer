package org.example.persistencemodule.infrastructure.outbound.repository;

import org.example.persistencemodule.infrastructure.outbound.entity.TransmitterPacketEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface JpaTransmitterPacketRepository extends JpaRepository<TransmitterPacketEntity, UUID> {
}

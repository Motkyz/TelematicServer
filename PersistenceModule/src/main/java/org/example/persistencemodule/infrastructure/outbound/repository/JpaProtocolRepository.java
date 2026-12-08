package org.example.persistencemodule.infrastructure.outbound.repository;

import org.example.shared.domain.ProtocolModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface JpaProtocolRepository extends JpaRepository<ProtocolModel, UUID> {
}

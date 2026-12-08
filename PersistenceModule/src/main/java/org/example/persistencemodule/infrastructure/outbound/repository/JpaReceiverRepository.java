package org.example.persistencemodule.infrastructure.outbound.repository;

import org.example.shared.domain.ReceiverModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface JpaReceiverRepository extends JpaRepository<ReceiverModel, UUID> {
}

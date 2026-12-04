package org.example.persistencemodule.infrastructure.outbound.repository;

import org.example.persistencemodule.infrastructure.outbound.entity.NavigationEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.UUID;

public interface JpaNavigationRepository extends CrudRepository<NavigationEntity, UUID> {
}

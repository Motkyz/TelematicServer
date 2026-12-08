package org.example.persistencemodule.infrastructure.outbound.repository;

import org.example.persistencemodule.infrastructure.outbound.entity.CompanyEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface JpaCompanyRepository extends JpaRepository<CompanyEntity, UUID> {
}

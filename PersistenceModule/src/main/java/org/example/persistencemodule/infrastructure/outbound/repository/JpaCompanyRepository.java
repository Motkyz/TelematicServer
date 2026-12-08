package org.example.persistencemodule.infrastructure.outbound.repository;

import org.example.shared.domain.CompanyModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface JpaCompanyRepository extends JpaRepository<CompanyModel, UUID> {
}

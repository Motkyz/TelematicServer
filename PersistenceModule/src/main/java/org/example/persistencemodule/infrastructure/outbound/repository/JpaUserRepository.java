package org.example.persistencemodule.infrastructure.outbound.repository;

import org.example.shared.domain.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface JpaUserRepository extends JpaRepository<UserModel, UUID> {
}

package org.example.shared.port.out;

import org.example.shared.domain.CompanyModel;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CompanyRepository {
    Optional<CompanyModel> findById(UUID id);

    List<CompanyModel> findAll();

    CompanyModel save(CompanyModel company);

    boolean deleteById(UUID id);

    boolean existsById(UUID id);
}

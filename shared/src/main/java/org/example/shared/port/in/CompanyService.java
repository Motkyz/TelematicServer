package org.example.shared.port.in;

import org.example.shared.domain.CompanyModel;

import java.util.List;
import java.util.UUID;

public interface CompanyService {
    CompanyModel getById(UUID id);

    List<CompanyModel> getAll();

    CompanyModel create(CompanyModel company);

    CompanyModel update(UUID id, CompanyModel company);

    boolean delete(UUID id);

    boolean exists(UUID id);
}

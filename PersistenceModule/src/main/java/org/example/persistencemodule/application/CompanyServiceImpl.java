package org.example.persistencemodule.application;

import org.example.shared.domain.CompanyModel;
import org.example.shared.port.in.CompanyService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class CompanyServiceImpl implements CompanyService {
    @Override
    public CompanyModel getById(UUID id) {
        return null;
    }

    @Override
    public List<CompanyModel> getAll() {
        return List.of();
    }

    @Override
    public CompanyModel create(CompanyModel company) {
        return null;
    }

    @Override
    public CompanyModel update(UUID id, CompanyModel company) {
        return null;
    }

    @Override
    public boolean delete(UUID id) {
        return false;
    }

    @Override
    public boolean exists(UUID id) {
        return false;
    }
}

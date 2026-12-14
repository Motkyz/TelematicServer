package org.example.persistencemodule.application;

import org.example.shared.domain.UserModel;
import org.example.shared.port.in.UserService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UserServiceImpl implements UserService {
    @Override
    public UserModel getById(UUID id) {
        return null;
    }

    @Override
    public List<UserModel> getAll() {
        return List.of();
    }

    @Override
    public List<UserModel> getByCompanyId(UUID companyId) {
        return List.of();
    }

    @Override
    public List<UserModel> getByParentId(UUID parentId) {
        return List.of();
    }

    @Override
    public UserModel getByLogin(String login) {
        return null;
    }

    @Override
    public UserModel create(UserModel user) {
        return null;
    }

    @Override
    public UserModel update(UUID id, UserModel user) {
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

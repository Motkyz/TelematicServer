package org.example.shared.port.in;

import org.example.shared.domain.UserModel;

import java.util.List;
import java.util.UUID;

public interface UserService {
    UserModel getById(UUID id);

    List<UserModel> getAll();

    List<UserModel> getByCompanyId(UUID companyId);

    List<UserModel> getByParentId(UUID parentId);

    UserModel getByLogin(String login);

    UserModel create(UserModel user);

    UserModel update(UUID id, UserModel user);

    boolean delete(UUID id);

    boolean exists(UUID id);
}

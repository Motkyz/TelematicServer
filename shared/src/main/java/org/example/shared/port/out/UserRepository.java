package org.example.shared.port.out;

import org.example.shared.domain.UserModel;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository {

    Optional<UserModel> findById(UUID id);

    List<UserModel> findAll();

    List<UserModel> findByCompanyId(UUID companyId);

    List<UserModel> findByParentId(UUID parentId);

    Optional<UserModel> findByLogin(String login);

    UserModel save(UserModel user);

    boolean deleteById(UUID id);

    boolean existsById(UUID id);
}
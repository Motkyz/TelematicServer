package org.example.shared.domain;

import java.time.Instant;
import java.util.UUID;

public record UserModel(
        UUID id,
        UUID companyId,
        UUID parentId,
        String name,
        String lastname,
        String login,
        String password,
        String email,
        String state,
        String remark,
        Instant createdAt,
        Instant lastActivity,
        String locale,
        Instant updatedAt
) {
}
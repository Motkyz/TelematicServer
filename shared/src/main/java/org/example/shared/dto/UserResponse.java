package org.example.shared.dto;

import java.time.Instant;
import java.util.UUID;

public record UserResponse(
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

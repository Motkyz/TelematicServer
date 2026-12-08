package org.example.shared.domain;

import java.time.Instant;
import java.util.UUID;

public record CompanyModel (
        UUID id,
        String name,
        String email,
        String phone,
        String state,
        String remark,
        Instant createdAt,
        String inn,
        String kpp,
        String locale,
        int killerPeriod,
        Instant updatedAt
){
}

package org.example.shared.dto;

import java.time.Instant;
import java.util.UUID;

public record CompanyResponse (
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

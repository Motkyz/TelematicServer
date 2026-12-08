package org.example.shared.domain;

import java.util.UUID;

public record ProtocolModel(
        UUID id,
        String name,
        String version
) {
}
package org.example.shared.domain;

import java.util.UUID;

public record RawNavigationModel(
        UUID id,
        String data
) {
}
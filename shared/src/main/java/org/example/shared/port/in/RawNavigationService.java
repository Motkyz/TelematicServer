package org.example.shared.port.in;

import org.example.shared.domain.RawNavigationModel;

import java.util.UUID;

public interface RawNavigationService {
    RawNavigationModel getById(UUID id);

    RawNavigationModel create(RawNavigationModel rawNavigation);

    boolean delete(UUID id);
}

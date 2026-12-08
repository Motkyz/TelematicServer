package org.example.shared.port.out;

import org.example.shared.domain.RawNavigationModel;

import java.util.Optional;
import java.util.UUID;

public interface RawNavigationRepository {

    Optional<RawNavigationModel> findById(UUID id);

    RawNavigationModel save(RawNavigationModel rawNavigation);

    boolean deleteById(UUID id);
}
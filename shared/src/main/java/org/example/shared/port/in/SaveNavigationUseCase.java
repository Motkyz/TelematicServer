package org.example.shared.port.in;

import org.example.shared.domain.NavigationModel;

public interface SaveNavigationUseCase {
    NavigationModel save(NavigationModel model);
}

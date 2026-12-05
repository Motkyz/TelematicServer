package org.example.shared.port.out;

import org.example.shared.domain.NavigationModel;

public interface NavigationRepository {

    NavigationModel save(NavigationModel model);
}

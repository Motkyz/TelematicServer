package org.example.shared.port.out;

import org.example.shared.dto.NavigationMessageDto;

public interface MessagePublisher {
    void publishNavigation(NavigationMessageDto message);
}

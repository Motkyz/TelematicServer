package org.example.shared.port.out;

import org.example.shared.dto.DeviceMessageDto;
import org.example.shared.dto.NavigationMessageDto;

public interface MessagePublisher {
    void publishDevice(DeviceMessageDto message);
    void publishNavigation(NavigationMessageDto message);
}

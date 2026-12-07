package org.example.shared.event;

import org.example.shared.dto.DeviceMessageDto;

public record DeviceMessageReceivedEvent(DeviceMessageDto message) {
}

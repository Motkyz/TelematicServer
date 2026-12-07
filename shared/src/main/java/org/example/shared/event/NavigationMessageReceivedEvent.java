package org.example.shared.event;

import org.example.shared.dto.NavigationMessageDto;

public record NavigationMessageReceivedEvent(NavigationMessageDto message) {
}

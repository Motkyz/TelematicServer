package org.example.app.config;

import org.example.shared.dto.DeviceMessageDto;
import org.example.shared.dto.NavigationMessageDto;
import org.example.shared.event.DeviceMessageReceivedEvent;
import org.example.shared.event.NavigationMessageReceivedEvent;
import org.example.shared.port.out.MessagePublisher;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("monolith")
public class InMemoryBrokerConfig {

    @Bean
    public MessagePublisher inMemoryDeviceMessagePublisher(ApplicationEventPublisher eventPublisher) {
        return new MessagePublisher() {
            @Override
            public void publishDevice(DeviceMessageDto message) {
                eventPublisher.publishEvent(new DeviceMessageReceivedEvent(message));
            }

            @Override
            public void publishNavigation(NavigationMessageDto message) {
                eventPublisher.publishEvent(new NavigationMessageReceivedEvent(message));
            }
        };
    }
}

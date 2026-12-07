package org.example.receivermodule.infrastructure.outbound;

import org.example.shared.dto.DeviceMessageDto;
import org.example.shared.dto.NavigationMessageDto;
import org.example.shared.messaging.QueueNames;
import org.example.shared.port.out.MessagePublisher;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("distributed")
public class RabbitMessagePublisher implements MessagePublisher {

    private final RabbitTemplate rabbitTemplate;

    @Autowired
    public RabbitMessagePublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @Override
    public void publishDevice(DeviceMessageDto message) {
        rabbitTemplate.convertAndSend(
                QueueNames.DEVICE_EXCHANGE,
                QueueNames.DEVICES_ROUTING_KEY,
                message
        );
    }

    @Override
    public void publishNavigation(NavigationMessageDto message) {
        rabbitTemplate.convertAndSend(
                QueueNames.DEVICE_EXCHANGE,
                QueueNames.NAVIGATION_ROUTING_KEY,
                message
        );
    }
}

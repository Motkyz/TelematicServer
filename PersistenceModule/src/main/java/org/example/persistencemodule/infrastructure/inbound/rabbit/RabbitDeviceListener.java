package org.example.persistencemodule.infrastructure.inbound.rabbit;

import org.example.shared.dto.DeviceMessageDto;
import org.example.shared.messaging.QueueNames;
import org.example.shared.port.in.SaveDeviceUseCase;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("distributed")
public class RabbitDeviceListener {

    private final SaveDeviceUseCase saveDeviceUseCase;

    @Autowired
    public RabbitDeviceListener(SaveDeviceUseCase saveDeviceUseCase) {
        this.saveDeviceUseCase = saveDeviceUseCase;
    }

    @RabbitListener(queues = QueueNames.DEVICES_QUEUE)
    public void onReading(DeviceMessageDto message) {
        saveDeviceUseCase.save(DeviceMessageDto.toDomain(message));
    }
}

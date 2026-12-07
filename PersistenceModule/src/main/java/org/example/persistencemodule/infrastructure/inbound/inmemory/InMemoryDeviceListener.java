package org.example.persistencemodule.infrastructure.inbound.inmemory;

import org.example.shared.dto.DeviceMessageDto;
import org.example.shared.event.DeviceMessageReceivedEvent;
import org.example.shared.port.in.SaveDeviceUseCase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@Profile("monolith")
public class InMemoryDeviceListener {

    private final SaveDeviceUseCase saveDeviceUseCase;

    @Autowired
    public InMemoryDeviceListener(SaveDeviceUseCase saveDeviceUseCase) {
        this.saveDeviceUseCase = saveDeviceUseCase;
    }

    @EventListener
    public void onDeviceReading(DeviceMessageReceivedEvent event) {
        saveDeviceUseCase.save(DeviceMessageDto.toDomain(event.message()));
    }
}

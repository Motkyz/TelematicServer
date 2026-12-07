package org.example.receivermodule.application;

import org.example.shared.dto.DeviceMessageDto;
import org.example.shared.dto.NavigationMessageDto;
import org.example.shared.port.out.MessagePublisher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ProcessDataService {

    private final MessagePublisher publisher;

    @Autowired
    public ProcessDataService(MessagePublisher publisher) {
        this.publisher = publisher;
    }

    public void processDevice(DeviceMessageDto message) {
        publisher.publishDevice(message);
    }

    public void processNavigation(NavigationMessageDto message) {
        publisher.publishNavigation(message);
    }
}

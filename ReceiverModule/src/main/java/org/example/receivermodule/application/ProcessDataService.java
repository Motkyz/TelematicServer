package org.example.receivermodule.application;

import org.example.shared.port.out.MessagePublisher;
import org.example.shared.protocol.DeviceMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ProcessDataService {

    private final MessagePublisher publisher;

    @Autowired
    public ProcessDataService(MessagePublisher publisher) {
        this.publisher = publisher;
    }

    public void process(DeviceMessage message) {
//        switch (message.type()) {
//            case "NAVIGATION" -> publisher.publishNavigation(toNaviDto(message));
////            case "STATUS"  -> publisher.publishDeviceStatus(toStatusDto(message));
//            default -> throw new IllegalArgumentException("Unknown type: " + message.type());
//        }
    }

//    public void processDevice(DeviceMessageDto message) {
//        publisher.publishDevice(message);
//    }
//
//    public void processNavigation(NavigationMessageDto message) {
//        publisher.publishNavigation(message);
//    }
}

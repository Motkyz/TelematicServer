package org.example.persistencemodule.infrastructure.inbound.rabbit;

import org.example.shared.dto.NavigationMessageDto;
import org.example.shared.messaging.QueueNames;
import org.example.shared.port.in.SaveNavigationUseCase;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("distributed")
public class RabbitNavigationListener {

    private final SaveNavigationUseCase saveNavigationUseCase;

    @Autowired
    public RabbitNavigationListener(SaveNavigationUseCase saveNavigationUseCase) {
        this.saveNavigationUseCase = saveNavigationUseCase;
    }

    @RabbitListener(queues = QueueNames.NAVIGATIONS_QUEUE)
    public void onReading(NavigationMessageDto message) {
        saveNavigationUseCase.save(NavigationMessageDto.toDomain(message));
    }
}

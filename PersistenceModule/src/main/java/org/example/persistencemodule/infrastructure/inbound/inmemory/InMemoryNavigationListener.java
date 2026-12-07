package org.example.persistencemodule.infrastructure.inbound.inmemory;

import org.example.shared.dto.NavigationMessageDto;
import org.example.shared.event.NavigationMessageReceivedEvent;
import org.example.shared.port.in.SaveNavigationUseCase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@Profile("monolith")
public class InMemoryNavigationListener {

    private final SaveNavigationUseCase saveNavigationUseCase;

    @Autowired
    public InMemoryNavigationListener(SaveNavigationUseCase saveNavigationUseCase) {
        this.saveNavigationUseCase = saveNavigationUseCase;
    }

    @EventListener
    public void onNavigationReading(NavigationMessageReceivedEvent event) {
        saveNavigationUseCase.save(NavigationMessageDto.toDomain(event.message()));
    }
}

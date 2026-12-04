package org.example.persistencemodule.application;

import domain.NavigationModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import port.in.SaveNavigationUseCase;
import port.out.NavigationRepository;

@Service
public class NavigationService implements SaveNavigationUseCase {

    private final NavigationRepository repository;

    @Autowired
    public NavigationService(NavigationRepository repository) {
        this.repository = repository;
    }


    @Override
    public NavigationModel save(NavigationModel model) {
        return repository.save(model);
    }
}

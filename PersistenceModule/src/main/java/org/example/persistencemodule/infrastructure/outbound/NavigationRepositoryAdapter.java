package org.example.persistencemodule.infrastructure.outbound;

import org.example.shared.domain.NavigationModel;
import jakarta.transaction.Transactional;
import lombok.experimental.ExtensionMethod;
import org.example.persistencemodule.infrastructure.outbound.entity.NavigationEntity;
import org.example.persistencemodule.infrastructure.outbound.mappers.NavigationMapper;
import org.example.persistencemodule.infrastructure.outbound.repository.JpaNavigationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.example.shared.port.out.NavigationRepository;

@Repository
@ExtensionMethod(NavigationMapper.class)
public class NavigationRepositoryAdapter implements NavigationRepository {

    private final JpaNavigationRepository repository;

    @Autowired
    public NavigationRepositoryAdapter(JpaNavigationRepository repository) {
        this.repository = repository;
    }


    @Override
    @Transactional
    public NavigationModel save(NavigationModel model) {
        NavigationEntity entity = model.toEntity();
        NavigationEntity saved = repository.save(entity);
        return saved.toDomain();
    }
}

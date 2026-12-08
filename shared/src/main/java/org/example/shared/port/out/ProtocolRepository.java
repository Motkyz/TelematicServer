package org.example.shared.port.out;

import org.example.shared.domain.ProtocolModel;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProtocolRepository {

    Optional<ProtocolModel> findById(UUID id);

    List<ProtocolModel> findAll();

    Optional<ProtocolModel> findByNameAndVersion(String name, String version);

    ProtocolModel save(ProtocolModel protocol);

    boolean deleteById(UUID id);
}

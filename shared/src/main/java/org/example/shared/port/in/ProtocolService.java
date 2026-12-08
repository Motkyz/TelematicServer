package org.example.shared.port.in;

import org.example.shared.domain.ProtocolModel;

import java.util.List;
import java.util.UUID;

public interface ProtocolService {
    ProtocolModel getById(UUID id);

    List<ProtocolModel> getAll();

    ProtocolModel getByNameAndVersion(String name, String version);

    ProtocolModel create(ProtocolModel protocol);

    ProtocolModel update(UUID id, ProtocolModel protocol);

    boolean delete(UUID id);
}

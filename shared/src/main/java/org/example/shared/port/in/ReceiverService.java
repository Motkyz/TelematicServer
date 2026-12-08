package org.example.shared.port.in;

import org.example.shared.domain.ReceiverModel;

import java.util.List;
import java.util.UUID;

public interface ReceiverService {
    ReceiverModel getById(UUID id);

    List<ReceiverModel> getAll();

    List<ReceiverModel> getByUserId(UUID userId);

    ReceiverModel create(ReceiverModel receiver);

    ReceiverModel update(UUID id, ReceiverModel receiver);

    boolean delete(UUID id);

    boolean exists(UUID id);

    boolean changeState(UUID id);
}

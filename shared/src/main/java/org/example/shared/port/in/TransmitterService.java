package org.example.shared.port.in;

import org.example.shared.domain.TransmitterModel;

import java.util.List;
import java.util.UUID;

public interface TransmitterService {
    TransmitterModel getById(UUID id);

    List<TransmitterModel> getAll();

    List<TransmitterModel> getByUserId(UUID userId);

    TransmitterModel getByName(String name);

    TransmitterModel create(TransmitterModel transmitter);

    TransmitterModel update(UUID id, TransmitterModel transmitter);

    boolean delete(UUID id);

    boolean exists(UUID id);

    boolean changeState(UUID id);
}

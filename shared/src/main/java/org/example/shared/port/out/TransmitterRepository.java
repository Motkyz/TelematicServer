package org.example.shared.port.out;

import org.example.shared.domain.TransmitterModel;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TransmitterRepository {
    Optional<TransmitterModel> findById(UUID id);

    List<TransmitterModel> findAll();

    List<TransmitterModel> findByUserId(UUID userId);

    Optional<TransmitterModel> findByName(String name);

    TransmitterModel save(TransmitterModel transmitter);

    boolean deleteById(UUID id);

    boolean existsById(UUID id);

}

package org.example.shared.port.out;

import org.example.shared.domain.ReceiverModel;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ReceiverRepository {

    Optional<ReceiverModel> findById(UUID id);

    List<ReceiverModel> findAll();

    List<ReceiverModel> findByUserId(UUID userId);

    ReceiverModel save(ReceiverModel receiver);

    boolean deleteById(UUID id);

    boolean existsById(UUID id);
}
package org.example.shared.port.out;

import org.example.shared.domain.TransmitterPacketModel;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TransmitterPacketRepository {
    Optional<TransmitterPacketModel> findById(UUID id);

    List<TransmitterPacketModel> findLatestByTransmitterId(
            UUID transmitterId,
            int limit
    );

    List<TransmitterPacketModel> findUnsentByTransmitterId(
            UUID transmitterId,
            int limit
    );

    TransmitterPacketModel save(TransmitterPacketModel packet);

    boolean deleteById(UUID id);

}

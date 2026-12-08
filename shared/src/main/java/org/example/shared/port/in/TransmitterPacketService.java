package org.example.shared.port.in;

import org.example.shared.domain.TransmitterPacketModel;

import java.util.List;
import java.util.UUID;

public interface TransmitterPacketService {
    TransmitterPacketModel getById(UUID id);

    List<TransmitterPacketModel> getLatestByTransmitterId(UUID transmitterId, int limit);

    List<TransmitterPacketModel> getUnsentByTransmitterId(UUID transmitterId, int limit);

    TransmitterPacketModel create(TransmitterPacketModel packet);

    boolean delete(UUID id);
}

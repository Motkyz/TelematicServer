package org.example.shared.protocol;

import java.util.List;
import java.util.Optional;

public interface ProtocolHandler {

    String protocolName();

    /**
     * Разобрать один "сырой" фрейм (без \r\n, как его отдал Netty),
     * Внутри handler сам определяет тип пакета, проверяет CRC и решает,
     * что делать; вернуть доменные сообщения, вернуть ошибку или проигнорировать
     */
    ProtocolResult handle(byte[] rawFrame);

    record ProtocolResult(List<DeviceMessage> messages, Optional<byte[]> response) {

        public static ProtocolResult empty() {
            return new ProtocolResult(List.of(), Optional.empty());
        }

        public static ProtocolResult messagesOnly(List<DeviceMessage> messages) {
            return new ProtocolResult(messages, Optional.empty());
        }

        public static ProtocolResult withResponse(List<DeviceMessage> messages, byte[] response) {
            return new ProtocolResult(messages, Optional.of(response));
        }
    }
}

package org.example.shared.protocol.wialon;

import org.example.shared.protocol.DeviceMessage;
import org.example.shared.protocol.ProtocolHandler;

import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class WialonIpsProtocolHandler implements ProtocolHandler {

    private static final DateTimeFormatter WIALON_DATE =
            DateTimeFormatter.ofPattern("ddMMyyHHmmss");

    // Ответы сервера по типам пакетов
    private static final Map<String, String> ACK = Map.of(
            "L", "#AL#1\r\n",
            "SD", "#ASD#1\r\n",
            "D", "#AD#1\r\n",
            "B", "#AB#1\r\n",
            "P", "#AP#\r\n"
    );

    // Ответы сервера по типам ошибок
    private static final Map<String, String> CRC_ERROR = Map.of(
            "L", "#AL#10\r\n",
            "SD", "#ASD#13\r\n",
            "D", "#AD#16\r\n",
            "B", "#AB#\r\n"
    );

    @Override
    public String protocolName() {
        return "wialon-ips";
    }

    @Override
    public ProtocolResult handle(byte[] rawFrame) {
        String line = new String(rawFrame, StandardCharsets.UTF_8).trim();
        if (line.isEmpty() || !line.startsWith("#")) return ProtocolResult.empty();

        int secondHash = line.indexOf('#', 1);
        if (secondHash < 0) return ProtocolResult.empty();

        String packetType = line.substring(1, secondHash);
        String payloadWithCrc = line.substring(secondHash + 1);


        // Wialon IPS v2.0: CRC - последние 4 символа перед \r\n
        // Если пакет без CRC (т.е. v1.1), то обрабатываем как есть
        String payload;
        boolean crcValid = true;

        if (payloadWithCrc.length() >= 4) {
            String crcHex = payloadWithCrc.substring(payloadWithCrc.length() - 4);
            payload = payloadWithCrc.substring(0, payloadWithCrc.length() - 4);

            // CRC считается по payload (всё между #PT# и CRC)
            int expected = WialonCrc16.compute(
                    payload.getBytes(StandardCharsets.UTF_8), 0, payload.length()
            );
            int actual;
            try {
                actual = WialonCrc16.parseHex(crcHex);
            } catch (NumberFormatException e) {
                actual = -1;
            }
            crcValid = expected == actual;
        } else {
            payload = payloadWithCrc; // v1.1 или короткий пакет
        }

        // При неверном CRC - возвращаем код ошибки, устройство повторит пакет
        if (!crcValid) {
            String error = CRC_ERROR.get(packetType);
            return error != null
                    ? ProtocolResult.withResponse(List.of(), error.getBytes(StandardCharsets.UTF_8))
                    : ProtocolResult.empty();
        }

        // При верном CRC - разбираем payload
        List<DeviceMessage> messages = switch (packetType) {
            case "L" -> List.of();
            case "SD" -> List.of(parseShortData(payload));
            case "D" -> List.of(parseExtendedData(payload));
            case "B" -> parseBlackBox(payload);
            case "P" -> List.of();
            default -> List.of();
        };

        String ack = ACK.get(packetType);
        return ack != null
                ? ProtocolResult.withResponse(messages, ack.getBytes(StandardCharsets.UTF_8))
                : ProtocolResult.messagesOnly(messages);
    }

    // Парсинг SD
    private DeviceMessage parseShortData(String payload) {
        String[] p = payload.split(";", -1);
        Instant ts = parseTimestamp(p[0], p[1]);
        return DeviceMessage.reading("wialon", ts, Map.of(), List.of());
    }

    // Парсинг D
    private DeviceMessage parseExtendedData(String payload) {
        String[] p = payload.split(";", -1);
        Instant ts = parseTimestamp(p[0], p[1]);
        return DeviceMessage.reading("wialon", ts, Map.of(), List.of());
    }

    // Парсинг B
    private List<DeviceMessage> parseBlackBox(String payload) {
        String[] records = payload.split("\\|");
        List<DeviceMessage> list = new ArrayList<>();
        for (int i = 0; i < records.length - 1; i++) { // Последний - crc
            list.add(parseShortData(records[i]));
        }
        return list;
    }

    private Instant parseTimestamp(String data, String time) {
        try {
            return LocalDateTime.parse(data + time, WIALON_DATE).toInstant(ZoneOffset.UTC);
        } catch (Exception e) {
            return Instant.now();
        }
    }
}

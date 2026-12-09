package org.example.shared.protocol;

import java.time.Instant;
import java.util.List;
import java.util.Map;

public record DeviceMessage(
        String type,                        // "READING" | "STATUS" | "BLACKBOX" | ...
        String deviceId,                    // IMEI, серийник, MAC — что есть
        Instant timestamp,                  // время события (не приёма!)
        Map<Integer, List<Long>> generalInputs,  // входы (для reading)
        List<byte[]> extraHex,              // доп. данные (для reading)
        String status,                      // "ONLINE" | "OFFLINE" | "ERROR" (для status)
        String details                      // произвольные детали (для status)
) {
    public static DeviceMessage reading(String deviceId, Instant ts,
                                        Map<Integer, List<Long>> inputs,
                                        List<byte[]> extra) {
        return new DeviceMessage("READING", deviceId, ts, inputs, extra, null, null);
    }

    public static DeviceMessage status(String deviceId, Instant ts,
                                       String status, String details) {
        return new DeviceMessage("STATUS", deviceId, ts, null, null, status, details);
    }
}

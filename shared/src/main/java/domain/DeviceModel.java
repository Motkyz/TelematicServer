package domain;

import java.util.UUID;

public record DeviceModel(
        UUID id,
        String imeiName
) {
}

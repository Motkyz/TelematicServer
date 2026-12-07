package org.example.persistencemodule.infrastructure.outbound.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "navigations")
public class NavigationEntity {

    @Id
    @Column(name = "id", nullable = false)
    private UUID id = UUID.randomUUID();

    @Column(name = "device_id", nullable = false)
    private UUID deviceId;

    @Column(name = "raw_data_id", nullable = false)
    private UUID rawDataId;

    @Column(name = "server_time", nullable = false)
    private Instant serverTime;

    @Column(name = "device_time")
    private Instant deviceTime;

    @Column(name = "latitude")
    private Double latitude;

    @Column(name = "longitude")
    private Double longitude;

    @Column(name = "coords_valid", nullable = false)
    private Boolean coordsValid;

    @Column(name = "message")
    private String message;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt = Instant.now();


//    @Getter
//    private Double altitude;

//    @Getter
//    @Column(name = "speed_kmh")
//    private Double speedKmh;
//
//    @Getter
//    private Float direction;
//
//    @Getter
//    private Float acceleration;

//    @Getter
//    @Column(name = "satellites_count")
//    private Integer satellitesCount;
//
//    @Getter
//    @Column(name = "glonass_count")
//    private Integer glonassCount;
//
//    @Getter
//    private Double hdop;
//
//    @Getter
//    private Double vdop;

//    @Getter
//    private Float voltage;
//
//    @Getter
//    @Column(name = "native_flags")
//    private Long nativeFlags;
//
//    @Getter
//    private Long flags;
//
//    @Getter
//    private byte[] filter;
//
//    @Getter
//    private Integer mileage;

//    @Getter
//    @JdbcTypeCode(SqlTypes.JSON)
//    @Column(name = "general_inputs", columnDefinition = "jsonb")
//    private Map<Integer, List<Long>> generalInputs;
//
//    @Getter
//    @Column(name = "extra_hex")
//    private byte[][] extraHex;
}

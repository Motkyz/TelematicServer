package org.example.persistencemodule.infrastructure.outbound.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.Type;
import org.hibernate.type.SqlTypes;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "navigations")
public class NavigationEntity {

    @Getter
    @Id
    private UUID id;

    @Getter
    @Column(name = "device_id")
    private UUID deviceId;

    @Getter
    @Column(name = "raw_data_id")
    private UUID rawDataId;

    @Getter
    @Column(name = "server_time")
    private Instant serverTime;

    @Getter
    @Column(name = "device_time")
    private Instant deviceTime;

    @Getter
    private Double latitude;

    @Getter
    private Double longitude;

    @Getter
    private String message;

    @Getter
    @Column(name = "coords_valid")
    private Boolean coordsValid;

    @Getter
    @Column(name = "created_at")
    private Instant createdAt;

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

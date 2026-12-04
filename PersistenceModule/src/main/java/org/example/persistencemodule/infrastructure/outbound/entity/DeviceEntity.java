package org.example.persistencemodule.infrastructure.outbound.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "devices")
public class DeviceEntity {

    @Id
    @Getter
    private UUID id;

    @Getter
    @Column(name = "imei_name")
    private String imeiName;

    @Getter
    @Column(name = "device_type")
    private String deviceType;

    @Getter
    @Column(name = "cliend_id")
    private Long clientId;

    @Getter
    @Column(name = "black_date")
    private Instant blackDate;

    @Getter
    private String password;

    @Getter
    @Column(name = "last_session")
    private Instant lastSession;

    @Getter
    @Column(name = "list_size")
    private Long lastSize;

    @Getter
    @Column(name = "last_id")
    private Long lastId;

    @Getter
    @Column(name = "upload_id")
    private Long uploadId;

    @Getter
    @Column(name = "query_id")
    private Long queryId;

    @Getter
    private String comment;

    @Getter
    private String number;

    @Getter
    private String model;

    @Getter
    private String remark;

    @Getter
    @Column(name = "comment_time")
    private Instant commentTime;

    @Getter
    @Column(name = "check_time")
    private Instant checkTime;

    @Getter
    @Column(name = "license_time")
    private Instant licenseTime;

    @Getter
    @Column(name = "limit_time")
    private Instant limitTime;

    @Getter
    @Column(name = "activate_time")
    private Instant activateTime;

    @Getter
    private Double balance;

    @Getter
    @Column(name = "last_activity")
    private Instant lastActivity;

    @Getter
    @Column(name = "input_mapper")
    private byte[] inputMapper;

    @Getter
    @Column(name = "simCard")
    private String simCard;
}

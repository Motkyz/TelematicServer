package org.example.persistencemodule.infrastructure.outbound.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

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
@Table(name = "devices")
public class DeviceEntity {

    @Id
    @Column(name = "id", nullable = false)
    private UUID id = UUID.randomUUID();

    @Column(name = "imei_name", nullable = false, length = 50)
    private String imeiName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;

    @Column(name = "black_date")
    private Instant blackDate;

    @Column(name = "license_date")
    private Instant licenseDate;

    @Column(name = "password", nullable = false, length = 50)
    private String password;

    @Column(name = "last_activity", nullable = false)
    private Instant lastActivity;

    @Column(name = "last_size", nullable = false)
    private Long lastSize = 0L;

    @Column(name = "model", length = 256)
    private String model = "";

    @Column(name = "remark")
    private String remark;

    @Column(name = "input_mapper")
    private byte[] inputMapper;

    @Column(name = "state")
    private Boolean state;

    @Column(name = "created_at")
    private Instant createdAt = Instant.now();

    @Column(name = "update_at")
    private Instant updatedAt = Instant.now();

//    @Getter
//    @Column(name = "device_type")
//    private String deviceType;

//    @Getter
//    @Column(name = "last_session")
//    private Instant lastSession;
//

//    @Getter
//    @Column(name = "last_id")
//    private Long lastId;

//    @Getter
//    @Column(name = "upload_id")
//    private Long uploadId;
//
//    @Getter
//    @Column(name = "query_id")
//    private Long queryId;

//    @Getter
//    private String comment;
//
//    @Getter
//    private String number;

//    @Getter
//    @Column(name = "comment_time")
//    private Instant commentTime;
//
//    @Getter
//    @Column(name = "check_time")
//    private Instant checkTime;

//    @Getter
//    @Column(name = "license_time")
//    private Instant licenseTime;
//
//    @Getter
//    @Column(name = "limit_time")
//    private Instant limitTime;
//
//    @Getter
//    @Column(name = "activate_time")
//    private Instant activateTime;

//    @Getter
//    private Double balance;

//    @Getter
//    @Column(name = "simCard")
//    private String simCard;
}

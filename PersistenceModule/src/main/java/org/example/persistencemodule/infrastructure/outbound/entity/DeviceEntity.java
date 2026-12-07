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
    @GeneratedValue(strategy = GenerationType.UUID)
    @Getter
    private UUID id;

    @Getter
    @Column(name = "imei_name")
    private String imeiName;

    @Getter
    @Column(name = "user_id")
    private UUID userId;

    @Getter
    @Column(name = "black_date")
    private Instant blackDate;

    @Getter
    @Column(name = "license_date")
    private Instant licenseDate;

    @Getter
    private String password;

    @Getter
    private String model;

    @Getter
    private String remark;

    @Getter
    private Boolean state;

    @Getter
    @Column(name = "last_activity")
    private Instant lastActivity;

    @Getter
    @Column(name = "list_size")
    private Long lastSize;

    @Getter
    @Column(name = "input_mapper")
    private byte[] inputMapper;

    @Getter
    @Column(name = "created_at")
    private Instant createdAt;

    @Getter
    @Column(name = "updated_at")
    private Instant updatedAt;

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

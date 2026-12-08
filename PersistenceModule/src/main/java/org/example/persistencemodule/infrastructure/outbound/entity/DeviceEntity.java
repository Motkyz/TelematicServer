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

    @Column(name = "state")
    private Boolean state;

    @Column(name = "input_mapper")
    private byte[] inputMapper;

    @Column(name = "created_at")
    private Instant createdAt = Instant.now();

    @Column(name = "updated_at")
    private Instant updatedAt = Instant.now();
}

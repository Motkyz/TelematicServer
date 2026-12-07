package org.example.persistencemodule.infrastructure.outbound.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "device_parameters")
public class DeviceParameterEntity {

    @Id
    @Column(name = "id", nullable = false)
    private UUID id = UUID.randomUUID();

    @Column(name = "device_id", nullable = false)
    private UUID deviceId;

    // Key - зарезервированное слово в postgreSQL, поэтому экранируется
    @Column(name = "\"key\"")
    private String key;

    @Column(name = "value")
    private String value;
}
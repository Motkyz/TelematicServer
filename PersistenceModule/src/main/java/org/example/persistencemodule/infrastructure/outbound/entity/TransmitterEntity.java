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
@Table(name = "transmitters")
public class TransmitterEntity {

    @Id
    @Column(name = "id", nullable = false)
    private UUID id = UUID.randomUUID();

    @Column(name = "name")
    private String name;

    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @Column(name = "host", nullable = false)
    private String host;

    @Column(name = "protocol_id", nullable = false)
    private UUID protocolId;

    @Column(name = "state", nullable = false)
    private Boolean state = false;

    @Column(name = "threads_count", nullable = false)
    private Integer threadsCount = 1;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt = Instant.now();

    @Column(name = "update_at")
    private Instant updatedAt = Instant.now();

    @Column(name = "error_ignoring", nullable = false)
    private Boolean errorIgnoring = false;

    @Column(name = "coords_check", nullable = false)
    private Boolean coordsCheck = false;
}
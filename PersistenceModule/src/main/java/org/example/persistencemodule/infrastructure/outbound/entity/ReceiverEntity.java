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
@Table(name = "receivers")
public class ReceiverEntity {

    @Id
    @Column(name = "id", nullable = false)
    private UUID id = UUID.randomUUID();

    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @Column(name = "name")
    private String name;

    @Column(name = "port", nullable = false)
    private Integer port;

    @Column(name = "protocol_id", nullable = false)
    private UUID protocolId;

    @Column(name = "state", nullable = false)
    private Boolean state = false;

    @Column(name = "timeout")
    private Integer timeout;

    @Column(name = "threads_count")
    private Integer threadsCount;

    @Column(name = "last_active")
    private Instant lastActive;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt = Instant.now();

    @Column(name = "updated_at")
    private Instant updatedAt = Instant.now();
}
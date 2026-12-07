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
@Table(name = "users")
public class UserEntity {

    @Id
    @Column(name = "id", nullable = false)
    private UUID id = UUID.randomUUID();;

    @Column(name = "company_id", nullable = false)
    private UUID companyId;

    @Column(name = "parent_id")
    private UUID parentId;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "lastname")
    private String lastname;

    @Column(name = "login", nullable = false)
    private String login;

    @Column(name = "password", nullable = false)
    private String password;

    @Column(name = "email", nullable = false)
    private String email;

    @Column(name = "state")
    private String state;

    @Column(name = "remark")
    private String remark;

    @Column(name = "created_at")
    private Instant createdAt = Instant.now();

    @Column(name = "last_activity")
    private Instant lastActivity;

    @Column(name = "locale", nullable = false)
    private String locale;

    @Column(name = "updated_at")
    private Instant updatedAt = Instant.now();

    //    @Column(name = "serial")
    //    private byte[] serial;

}
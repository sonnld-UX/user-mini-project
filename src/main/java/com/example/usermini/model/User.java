package com.example.usermini.model;

import io.micronaut.data.annotation.DateCreated;
import io.micronaut.data.annotation.DateUpdated;
import io.micronaut.serde.annotation.Serdeable;
import jakarta.persistence.*;
import lombok.Builder;

import java.time.LocalDateTime;

@Serdeable
@Entity
@Table(name = "users")
@Builder(toBuilder = true)
public record User(
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        Long id,

        @Column(nullable = false, unique = true)
        String email,

        @Column(nullable = false)
        String name,

        @Column(name = "password_hash", nullable = false)
        String passwordHash,

        @DateCreated
        @Column(name = "created_at", nullable = false)
        LocalDateTime createdAt,

        @DateUpdated
        @Column(name = "updated_at", nullable = false)
        LocalDateTime updatedAt
) {
}

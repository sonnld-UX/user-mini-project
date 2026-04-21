package com.example.usermini.dto;

import io.micronaut.core.annotation.Introspected;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Introspected
public record UserCreateForm(
        @NotBlank @Email String email,
        @NotBlank String name,
        @NotBlank @Size(min = 6, message = "Password must be at least 6 characters") String password
) {
}

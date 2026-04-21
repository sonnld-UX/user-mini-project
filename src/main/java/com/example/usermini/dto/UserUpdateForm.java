package com.example.usermini.dto;

import io.micronaut.core.annotation.Introspected;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Introspected
public record UserUpdateForm(
        @NotBlank @Email String email,
        @NotBlank String name,
        @Size(min = 6, message = "Password must be at least 6 characters") String password
) {
    public boolean hasNewPassword() {
        return password != null && !password.isBlank();
    }
}

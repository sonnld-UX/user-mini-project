package com.example.usermini.dto.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.serde.annotation.Serdeable;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Introspected
@Serdeable
@JsonIgnoreProperties(ignoreUnknown = true)
/**
 * Request DTO for updating user profile data.
 */
public record UserUpdateForm(
        @NotBlank @Email String email,
        @NotBlank String name,
        @Pattern(regexp = "^$|.{6,}", message = "Password must be at least 6 characters") String password
) {
    public boolean hasNewPassword() {
        return password != null && !password.isBlank();
    }
}

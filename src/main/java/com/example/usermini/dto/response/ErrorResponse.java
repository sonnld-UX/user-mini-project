package com.example.usermini.dto.response;

import io.micronaut.serde.annotation.Serdeable;
import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;

import java.util.Map;

@Value
@Builder
@Jacksonized
@Serdeable
/**
 * Standard JSON error response payload.
 */
public class ErrorResponse {
    /** Stable application-level error code. */
    String code;
    /** Human-readable error message. */
    String message;
    /** Optional detail map (for example validation field errors). */
    Map<String, String> errors;
}

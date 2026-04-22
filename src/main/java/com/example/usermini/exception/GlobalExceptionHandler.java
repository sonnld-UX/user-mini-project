package com.example.usermini.exception;

import com.example.usermini.dto.response.ErrorResponse;
import com.example.usermini.service.exception.DuplicateEmailException;
import com.example.usermini.service.exception.UserNotFoundException;
import io.micronaut.http.HttpRequest;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.HttpStatus;
import io.micronaut.http.MediaType;
import io.micronaut.http.server.exceptions.ExceptionHandler;
import jakarta.inject.Singleton;
import jakarta.validation.ConstraintViolationException;

import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.stream.Collectors;

@Singleton
/**
 * Centralized exception handler for both HTML and JSON clients.
 */
public class GlobalExceptionHandler implements ExceptionHandler<Exception, HttpResponse<?>> {

    @Override
    /**
     * Maps known domain and validation exceptions to consistent HTTP responses.
     *
     * @param request current HTTP request
     * @param exception thrown exception
     * @return HTTP response suitable for HTML redirect or JSON body
     */
    public HttpResponse<?> handle(HttpRequest request, Exception exception) {
        if (exception instanceof UserNotFoundException ex) {
            return buildResponse(request, HttpStatus.NOT_FOUND, "USER_NOT_FOUND", ex.getMessage());
        }
        if (exception instanceof DuplicateEmailException ex) {
            return buildResponse(request, HttpStatus.CONFLICT, "DUPLICATE_EMAIL", ex.getMessage());
        }
        if (exception instanceof ConstraintViolationException ex) {
            Map<String, String> errors = ex.getConstraintViolations().stream()
                    .collect(Collectors.toMap(
                            violation -> violation.getPropertyPath().toString(),
                            violation -> violation.getMessage(),
                            (first, second) -> first
                    ));
            return buildValidationResponse(request, errors);
        }
        return buildResponse(request, HttpStatus.INTERNAL_SERVER_ERROR, "INTERNAL_ERROR", "Unexpected error occurred");
    }

    /**
     * Builds a validation-error response.
     * HTML clients are redirected with flash message; API clients receive structured JSON.
     *
     * @param request current HTTP request
     * @param errors validation error map
     * @return bad request response representation
     */
    private HttpResponse<?> buildValidationResponse(HttpRequest<?> request, Map<String, String> errors) {
        if (wantsHtml(request)) {
            String message = errors.values().stream().collect(Collectors.joining(", "));
            String encoded = URLEncoder.encode(message, StandardCharsets.UTF_8);
            return HttpResponse.seeOther(URI.create("/users?error=" + encoded));
        }
        ErrorResponse body = ErrorResponse.builder()
                .code("VALIDATION_ERROR")
                .message("Validation failed")
                .errors(errors)
                .build();
        return HttpResponse.badRequest(body);
    }

    /**
     * Builds a generic domain error response.
     *
     * @param request current HTTP request
     * @param status HTTP status to return
     * @param code application-level error code
     * @param message human-readable error message
     * @return response for either HTML or JSON client
     */
    private HttpResponse<?> buildResponse(HttpRequest<?> request, HttpStatus status, String code, String message) {
        if (wantsHtml(request)) {
            String encoded = URLEncoder.encode(message, StandardCharsets.UTF_8);
            return HttpResponse.seeOther(URI.create("/users?error=" + encoded));
        }

        ErrorResponse body = ErrorResponse.builder()
                .code(code)
                .message(message)
                .errors(Map.of("path", request.getPath()))
                .build();
        return HttpResponse.status(status).body(body);
    }

    /**
     * Determines if request prefers HTML rendering.
     *
     * @param request current request
     * @return true when accepted media type includes text/html or any media type wildcard
     */
    private boolean wantsHtml(HttpRequest<?> request) {
        return request.getHeaders().accept().stream()
                .anyMatch(mediaType -> mediaType.equals(MediaType.TEXT_HTML_TYPE) || mediaType.equals(MediaType.ALL_TYPE));
    }
}

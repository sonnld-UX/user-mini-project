package com.example.usermini.controller.error;

import com.example.usermini.service.exception.DuplicateEmailException;
import com.example.usermini.service.exception.UserNotFoundException;
import io.micronaut.http.HttpRequest;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.HttpStatus;
import io.micronaut.http.MediaType;
import io.micronaut.http.server.exceptions.ExceptionHandler;
import jakarta.inject.Singleton;

import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.Instant;

@Singleton
public class GlobalExceptionHandler implements ExceptionHandler<Exception, HttpResponse<?>> {

    @Override
    public HttpResponse<?> handle(HttpRequest request, Exception exception) {
        if (exception instanceof UserNotFoundException ex) {
            return buildResponse(request, HttpStatus.NOT_FOUND, "USER_NOT_FOUND", ex.getMessage());
        }
        if (exception instanceof DuplicateEmailException ex) {
            return buildResponse(request, HttpStatus.CONFLICT, "DUPLICATE_EMAIL", ex.getMessage());
        }
        return buildResponse(request, HttpStatus.INTERNAL_SERVER_ERROR, "INTERNAL_ERROR", "Unexpected error occurred");
    }

    private HttpResponse<?> buildResponse(HttpRequest<?> request, HttpStatus status, String code, String message) {
        if (wantsHtml(request)) {
            String encoded = URLEncoder.encode(message, StandardCharsets.UTF_8);
            return HttpResponse.seeOther(URI.create("/users?error=" + encoded));
        }

        ApiErrorResponse body = new ApiErrorResponse(
                Instant.now(),
                status.getCode(),
                code,
                message,
                request.getPath()
        );
        return HttpResponse.status(status).body(body);
    }

    private boolean wantsHtml(HttpRequest<?> request) {
        return request.getHeaders().accept().stream()
                .anyMatch(mediaType -> mediaType.equals(MediaType.TEXT_HTML_TYPE) || mediaType.equals(MediaType.ALL_TYPE));
    }
}

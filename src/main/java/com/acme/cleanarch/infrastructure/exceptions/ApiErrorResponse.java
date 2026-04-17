package com.acme.cleanarch.infrastructure.exceptions;

import java.time.LocalDateTime;
import java.util.List;

public record ApiErrorResponse(
        LocalDateTime timestamp,
        int status,
        String error,
        String message,
        String path,
        List<FieldErrorResponse> fieldErrors
) {

    public static ApiErrorResponse of(LocalDateTime timestamp,
                                      int status,
                                      String error,
                                      String message,
                                      String path,
                                      List<FieldErrorResponse> fieldErrors) {
        return new ApiErrorResponse(timestamp, status, error, message, path, fieldErrors);
    }

    public record FieldErrorResponse(String field, String message) {
    }
}


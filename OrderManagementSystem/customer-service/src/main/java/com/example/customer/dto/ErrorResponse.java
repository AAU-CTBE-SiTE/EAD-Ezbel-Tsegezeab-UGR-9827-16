package com.example.customer.dto;

import java.time.LocalDateTime;

/**
 * Standard JSON body returned for every error.
 */
public record ErrorResponse(
        LocalDateTime timestamp,
        int status,
        String error,
        String message,
        String path) {
}

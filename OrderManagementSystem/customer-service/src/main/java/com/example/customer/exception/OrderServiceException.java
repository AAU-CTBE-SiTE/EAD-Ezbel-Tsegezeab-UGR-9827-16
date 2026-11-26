package com.example.customer.exception;

import org.springframework.http.HttpStatus;

/**
 * Thrown when Customer Service cannot get a valid answer from Order Service.
 * Carries the HTTP status that should be returned to the client.
 */
public class OrderServiceException extends RuntimeException {

    private final HttpStatus status;

    public OrderServiceException(HttpStatus status, String message, Throwable cause) {
        super(message, cause);
        this.status = status;
    }

    public HttpStatus getStatus() {
        return status;
    }
}

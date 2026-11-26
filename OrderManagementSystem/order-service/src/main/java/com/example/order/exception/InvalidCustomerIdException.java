package com.example.order.exception;

public class InvalidCustomerIdException extends RuntimeException {

    public InvalidCustomerIdException(Long customerId) {
        super("Invalid customer ID: " + customerId + ". The ID must be a positive number");
    }
}

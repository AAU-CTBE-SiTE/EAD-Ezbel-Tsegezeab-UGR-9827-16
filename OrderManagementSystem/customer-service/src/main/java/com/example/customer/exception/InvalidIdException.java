package com.example.customer.exception;

public class InvalidIdException extends RuntimeException {

    public InvalidIdException(Long id) {
        super("Invalid customer ID: " + id + ". The ID must be a positive number");
    }
}

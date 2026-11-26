package com.example.customer.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * Request body used to create or update a customer.
 */
public record CustomerRequest(
        @NotBlank(message = "name must not be blank") String name,
        @NotBlank(message = "email must not be blank")
        @Email(message = "email must be a valid email address") String email) {
}

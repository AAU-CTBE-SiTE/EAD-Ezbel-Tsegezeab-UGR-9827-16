package com.example.order.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

/**
 * Request body used to create an order.
 */
public record OrderRequest(
        @NotBlank(message = "product must not be blank") String product,
        @NotNull(message = "amount is required")
        @Positive(message = "amount must be greater than 0") Double amount,
        @NotNull(message = "customerId is required")
        @Positive(message = "customerId must be a positive number") Long customerId) {
}

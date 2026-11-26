package com.example.customer.dto;

/**
 * Represents one order as returned by the Order Service.
 */
public record OrderDto(String id, String product, Double amount, Long customerId) {
}

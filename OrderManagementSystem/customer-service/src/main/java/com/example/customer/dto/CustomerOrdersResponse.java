package com.example.customer.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * Final response of GET /customers/{id}/orders:
 * customer data (from MySQL) combined with orders (from Order Service / MongoDB).
 * The "message" field only appears when the customer has no orders.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record CustomerOrdersResponse(
        Long customerId,
        String customerName,
        String email,
        List<OrderDto> orders,
        String message) {
}

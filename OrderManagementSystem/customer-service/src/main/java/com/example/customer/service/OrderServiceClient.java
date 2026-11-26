package com.example.customer.service;

import com.example.customer.dto.OrderDto;
import com.example.customer.exception.OrderServiceException;
import java.util.List;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

/**
 * Talks to the Order Service over HTTP using Spring's RestClient.
 * Calls: GET {order.service.url}/orders/customer/{customerId}
 */
@Component
public class OrderServiceClient {

    private final RestClient restClient;

    public OrderServiceClient(RestClient orderServiceRestClient) {
        this.restClient = orderServiceRestClient;
    }

    public List<OrderDto> getOrdersByCustomerId(Long customerId) {
        try {
            List<OrderDto> orders = restClient.get()
                    .uri("/orders/customer/{customerId}", customerId)
                    .retrieve()
                    .body(new ParameterizedTypeReference<List<OrderDto>>() {
                    });
            return orders == null ? List.of() : orders;

        } catch (ResourceAccessException ex) {
            // Order Service is down, unreachable, or too slow
            throw new OrderServiceException(HttpStatus.SERVICE_UNAVAILABLE,
                    "Unable to communicate with Order Service. Make sure it is running on port 9090",
                    ex);

        } catch (RestClientResponseException ex) {
            // Order Service answered, but with an error status (4xx / 5xx)
            int statusCode = ex.getStatusCode().value();
            if (statusCode == HttpStatus.SERVICE_UNAVAILABLE.value()) {
                throw new OrderServiceException(HttpStatus.SERVICE_UNAVAILABLE,
                        "Order Service is running but cannot reach its database (MongoDB)", ex);
            }
            throw new OrderServiceException(HttpStatus.BAD_GATEWAY,
                    "Order Service returned an unexpected response (HTTP " + statusCode + ")", ex);
        }
    }
}

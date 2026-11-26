package com.example.customer.config;

import java.time.Duration;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

/**
 * Creates the RestClient used to call the Order Service.
 */
@Configuration
public class RestClientConfig {

    @Bean
    public RestClient orderServiceRestClient(
            @Value("${order.service.url}") String orderServiceUrl,
            @Value("${order.service.connect-timeout-ms}") long connectTimeoutMs,
            @Value("${order.service.read-timeout-ms}") long readTimeoutMs) {

        SimpleClientHttpRequestFactory requestFactory = new SimpleClientHttpRequestFactory();
        requestFactory.setConnectTimeout(Duration.ofMillis(connectTimeoutMs));
        requestFactory.setReadTimeout(Duration.ofMillis(readTimeoutMs));

        return RestClient.builder()
                .baseUrl(orderServiceUrl)
                .requestFactory(requestFactory)
                .build();
    }
}

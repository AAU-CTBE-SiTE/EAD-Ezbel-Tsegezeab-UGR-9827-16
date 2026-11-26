package com.example.order.service;

import com.example.order.dto.OrderRequest;
import com.example.order.exception.InvalidCustomerIdException;
import com.example.order.exception.OrderNotFoundException;
import com.example.order.model.Order;
import com.example.order.repository.OrderRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Order createOrder(OrderRequest request) {
        Order order = new Order(request.product().trim(), request.amount(), request.customerId());
        return orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(String id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException(id));
    }

    /**
     * Returns every order whose customerId matches. An empty list is a valid
     * result (the customer simply has no orders), so it is returned with HTTP 200.
     */
    public List<Order> getOrdersByCustomerId(Long customerId) {
        if (customerId == null || customerId <= 0) {
            throw new InvalidCustomerIdException(customerId);
        }
        return orderRepository.findByCustomerId(customerId);
    }
}

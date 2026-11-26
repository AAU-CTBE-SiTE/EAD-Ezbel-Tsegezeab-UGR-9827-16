package com.example.customer.service;

import com.example.customer.dto.CustomerOrdersResponse;
import com.example.customer.dto.CustomerRequest;
import com.example.customer.dto.OrderDto;
import com.example.customer.entity.Customer;
import com.example.customer.exception.CustomerNotFoundException;
import com.example.customer.exception.InvalidIdException;
import com.example.customer.repository.CustomerRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final OrderServiceClient orderServiceClient;

    public CustomerService(CustomerRepository customerRepository, OrderServiceClient orderServiceClient) {
        this.customerRepository = customerRepository;
        this.orderServiceClient = orderServiceClient;
    }

    public Customer createCustomer(CustomerRequest request) {
        Customer customer = new Customer(request.name().trim(), request.email().trim());
        return customerRepository.save(customer);
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public Customer getCustomerById(Long id) {
        validateId(id);
        return customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException(id));
    }

    public Customer updateCustomer(Long id, CustomerRequest request) {
        Customer existing = getCustomerById(id);
        existing.setName(request.name().trim());
        existing.setEmail(request.email().trim());
        return customerRepository.save(existing);
    }

    public void deleteCustomer(Long id) {
        Customer existing = getCustomerById(id);
        customerRepository.delete(existing);
    }

    /**
     * Steps:
     * 1. Check the customer exists in MySQL (throws 404 if not).
     * 2. Ask Order Service (HTTP) for the orders of this customer.
     * 3. Combine customer data + orders into one response.
     */
    public CustomerOrdersResponse getCustomerWithOrders(Long id) {
        Customer customer = getCustomerById(id);
        List<OrderDto> orders = orderServiceClient.getOrdersByCustomerId(customer.getId());

        String message = orders.isEmpty() ? "No orders found for this customer" : null;

        return new CustomerOrdersResponse(
                customer.getId(),
                customer.getName(),
                customer.getEmail(),
                orders,
                message);
    }

    private void validateId(Long id) {
        if (id == null || id <= 0) {
            throw new InvalidIdException(id);
        }
    }
}

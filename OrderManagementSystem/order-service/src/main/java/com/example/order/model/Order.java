package com.example.order.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * An order stored in the "orders" collection of the order_db database.
 * customerId is a LOGICAL reference to a customer in Customer Service (MySQL);
 * there is no database-level foreign key between MongoDB and MySQL.
 */
@Document(collection = "orders")
public class Order {

    @Id
    private String id;

    private String product;

    private Double amount;

    private Long customerId;

    public Order() {
    }

    public Order(String product, Double amount, Long customerId) {
        this.product = product;
        this.amount = amount;
        this.customerId = customerId;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }
}

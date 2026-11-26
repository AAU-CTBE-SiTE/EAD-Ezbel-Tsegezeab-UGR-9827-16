# Order Management System

This is a university project built with **Spring Boot microservices**. It has two separate applications: Customer Service and Order Service.

## 1. What does the system do?

The system stores customer information and customer orders in two different databases.

| Service | Port | Database | What it does |
|---|---:|---|---|
| Customer Service | 8080 | MySQL (`customer_db`) | Creates, views, updates and deletes customers. It can also request a customer's orders. |
| Order Service | 9090 | MongoDB (`order_db`) | Creates and views orders. |

The main requirement is to get the orders that belong to a particular customer.

## 2. How are customers and orders connected?

Customer information is stored in MySQL. Order information is stored in MongoDB.

Each order has a `customerId` field. This value refers to the ID of a customer in the MySQL database.

For example:

**Customer in MySQL**

| id | name | email |
|---:|---|---|
| 1 | Abel | abel@gmail.com |

**Orders in MongoDB**

| product | amount | customerId |
|---|---:|---:|
| Laptop | 50000 | 1 |
| Phone | 20000 | 1 |

Both orders have `customerId` 1, so they belong to the customer whose ID is 1.

Because MySQL and MongoDB are separate databases, this is a **logical reference**, not a normal database foreign key. The services connect the information through the customer ID.

## 3. How do the services communicate?

When a user sends this request:

```http
GET http://localhost:8080/customers/1/orders
```

The following steps happen:

1. Customer Service receives the request.
2. Customer Service checks MySQL to see whether customer 1 exists.
3. Customer Service sends an HTTP request to Order Service:

   ```http
   GET http://localhost:9090/orders/customer/1
   ```

4. Order Service searches MongoDB for orders with `customerId` equal to 1.
5. Order Service sends the matching orders back to Customer Service.
6. Customer Service returns the customer information together with the orders.

This is called **inter-service communication**. In this project, the communication uses REST APIs and Spring's `RestClient`.

## 4. Project folders

```text
OrderManagementSystem/
├── customer-service/    Customer Service application
├── order-service/       Order Service application
├── postman/             Postman collection for testing the APIs
├── .env.example         Example environment variable names
├── .gitignore           Files Git should not upload
└── README.md            Project instructions
```

Each service has its own `pom.xml`, Java source code and `application.properties` file.

**Project purpose:** To demonstrate two Spring Boot microservices using separate databases and REST communication to retrieve the orders belonging to a customer.

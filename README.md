# 🚀 Spring Boot RestTemplate Microservices

A beginner-friendly Spring Boot Microservices project demonstrating communication between **Product Service** and **Order Service** using **RestTemplate**, **Spring Data JPA**, and **H2 Database**.

---

# 📖 Project Overview

This project consists of two independent Spring Boot microservices:

- 📦 Product Service
- 🛒 Order Service

The **Order Service** communicates with the **Product Service** using **RestTemplate** to fetch product details and automatically calculate the total order price.

---

# ✨ Features

- Product Management
- Order Management
- REST API Communication
- RestTemplate Integration
- Spring Data JPA
- H2 Database
- Layered Architecture
- DTO Pattern
- Automatic Price Calculation

---

# 🛠 Technologies Used

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- Maven
- RestTemplate
- Postman
- Git & GitHub

---

# 📂 Project Structure

```text
springboot-resttemplate-microservices
│
├── order-service
│
├── product-service
│
├── screenshots
│
├── README.md
│
└── LICENSE
```

---

# 🏗 Architecture

The Order Service communicates with the Product Service using RestTemplate.

![alt text](screenshots/architecture-diagram.png)

---

# 🔄 Working Flow

1. Client sends an Order Request.
2. Order Service receives the request.
3. Order Service calls Product Service using RestTemplate.
4. Product Service returns Product Details.
5. Order Service calculates:

```
Total Price = Product Price × Quantity
```

6. Final response is returned to the client.

---

# 📸 Screenshots

## Project Structure

![alt text](screenshots/project-structure.png)

---

## Product Service - H2 Database

![alt text](screenshots/product-h2-console.png)

---

## Order Service - H2 Database

![alt text](screenshots/order-h2-console.png)

---

## Product API

![alt text](screenshots/product-api-postman.png)

---

## Order API

![alt text](screenshots/order-api-postman.png)

---

# 🚀 REST APIs

## Product Service

| Method | Endpoint | Description |
|---------|----------|-------------|
| POST | /products | Add Product |
| GET | /products | Get All Products |
| GET | /products/{id} | Get Product by ID |

![alt text](screenshots/product-service-running.png)

---

## Order Service

| Method | Endpoint | Description |
|---------|----------|-------------|
| POST | /orders | Add Order |
| GET | /orders | Get All Orders |
| GET | /orders/details/{id} | Get Order Details |

![alt text](screenshots/order-service-running.png)

---

# 🗄 Database

### Product Table

| ID | Name | Price |
|----|------|------:|
| 1 | Laptop | 50000 |
| 2 | Mouse | 5000 |
| 3 | Keyboard | 8000 |

---

### Order Table

Stores:

- Order ID
- Product ID
- Quantity

The Order Service fetches the Product Price and calculates the Total Price dynamically.

---

# 📚 Concepts Used

- Spring Boot
- Microservices
- REST API
- RestTemplate
- Spring Data JPA
- Dependency Injection
- DTO
- Layered Architecture
- H2 Database
- Maven

---

# 🔮 Future Enhancements

- OpenFeign Client
- API Gateway
- Eureka Server
- Spring Security
- MySQL
- Docker
- Kubernetes

---

# 👩‍💻 Author

**Ishwarya M**

Artificial Intelligence & Data Science

Saveetha Engineering College

---

⭐ If you found this project useful, consider giving it a star!
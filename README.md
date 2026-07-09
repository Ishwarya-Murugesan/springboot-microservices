# springboot-microservices
Beginner-friendly Spring Boot Microservices project using RestTemplate, Spring Data JPA, H2 Database, and Maven.
# 🚀 Spring Boot RestTemplate Microservices

## 📖 Overview

This project demonstrates communication between two independent Spring Boot Microservices using **RestTemplate**.

The application consists of:

- 📦 Product Service
- 🛒 Order Service

The Order Service communicates with the Product Service to retrieve product information and calculate the total order price.

---

## ✨ Features

- Product Management
- Order Management
- REST API Communication
- RestTemplate Integration
- Spring Data JPA
- H2 Database
- Layered Architecture
- DTO Pattern

---

## 🛠 Technologies Used

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- Maven
- RestTemplate
- Git
- GitHub

---

## 📂 Project Structure

```text
springboot-resttemplate-microservices
│
├── product-service
└── order-service
```

---

## 🏗 Architecture

```text
Client
   │
   ▼
Order Service (8082)
   │
RestTemplate
   │
   ▼
Product Service (8081)
```

---

## 🚀 REST APIs

### Product Service

- POST /products
- GET /products
- GET /products/{id}

### Order Service

- POST /orders
- GET /orders
- GET /orders/{id}
- GET /orders/details/{id}

---

## 📌 Concepts Covered

- Spring Boot
- REST API
- Microservices
- RestTemplate
- DTO
- Dependency Injection
- Layered Architecture
- H2 Database

---

## 🔮 Future Enhancements

- OpenFeign
- API Gateway
- Eureka Server
- Spring Security
- Docker
- MySQL

---

## 👩‍💻 Author

**Ishwarya M**

Artificial Intelligence & Data Science

Saveetha Engineering College

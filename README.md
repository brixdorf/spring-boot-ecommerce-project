# 🛒 E-Commerce Backend System – Spring Boot

## 📌 Project Overview

This project is a **production-grade E-commerce backend system** built using **Spring Boot**, designed as part of the *
*Final Term Project for Backend Engineering**.

The application provides secure REST APIs for user management, product catalog, orders, payments, analytics, and
integrations, following **industry-standard layered architecture** and best practices.

---

## 🎯 Objectives

* Build a real-world backend system using Spring Boot
* Implement secure, scalable, and maintainable APIs
* Apply authentication, authorization, validation, caching, and integrations
* Follow clean architecture and coding standards
* Prepare an interview-ready backend portfolio project

---

## 🧱 Tech Stack

| Component         | Technology                   |
|-------------------|------------------------------|
| Backend           | Spring Boot                  |
| Language          | Java                         |
| Database          | PostgreSQL / MySQL / MongoDB |
| ORM               | Spring Data JPA              |
| Authentication    | JWT (JSON Web Token)         |
| Validation        | Jakarta Validation           |
| API Documentation | Swagger / OpenAPI            |
| Build Tool        | Maven                        |
| Version Control   | Git & GitHub                 |
| Configuration     | YAML (`application.yml`)     |

---

## 🏗️ Project Architecture

The project strictly follows the **layered architecture** mandated in the guidelines.

```
com.fpstrends.ecommerce
│
├── config        → Security, JWT, Swagger, Cache configs
├── controller    → REST API endpoints (no business logic)
├── service       → Business logic layer
├── repository    → Database access layer
├── model         → Entity / Domain models
├── dto           → Request & Response DTOs
├── exception     → Custom & global exception handling
├── util          → Utility/helper classes
│
└── ECommerceApplication.java
```

---

## 🔐 Authentication & Authorization

* User Registration & Login
* JWT token generation on login
* Token validation for protected APIs
* Role-based access control (Admin / User)
* Secure endpoints using Spring Security

---

## 👤 User Management Features

* User registration
* User login
* Role assignment
* JWT-based authentication
* Access-controlled APIs

---

## 🛍️ Core E-commerce Features

### Product Management

* Create product
* Update product
* Delete product
* Fetch product by ID
* List products with pagination & sorting
* Filter products (category, price, availability)

### Order Management

* Place order
* View order details
* List user orders
* Admin order management

---

## 🚀 Advanced Features Implemented

| Feature                   | Status |
|---------------------------|--------|
| Pagination & Sorting      | ✅      |
| Filtering                 | ✅      |
| Complex DB Queries        | ✅      |
| Global Exception Handling | ✅      |
| Input Validation          | ✅      |
| Caching                   | ✅      |
| File Upload               | ✅      |
| Email Notification        | ✅      |
| Rate Limiting             | ✅      |
| Analytics APIs            | ✅      |
| Swagger Documentation     | ✅      |

---

## 🔗 External Integrations

* Mock Payment Gateway

---

## 📊 Analytics APIs

* Total users
* Total orders
* Revenue statistics
* Most sold products
* User activity insights

---

## 📂 File Upload Support

* Product image upload
* Secure storage
* Validation for file type & size

---

## ⚠️ Exception Handling

* Global exception handling using `@ControllerAdvice`
* Custom exceptions
* Proper HTTP status codes
* Meaningful error responses

---

## 📘 API Documentation

Swagger UI is available at:

```
http://localhost:8080/swagger-ui/index.html
```

Provides:

* All API endpoints
* Request/response models
* Authorization support (JWT)

---

## ⚙️ Configuration

All environment-specific configurations are managed via:

```
src/main/resources/application.yml
```

Includes:

* Database config
* JWT secrets
* Email config
* Cache config

---

## ▶️ How to Run the Project

### Prerequisites

* Java 17+
* Maven
* MongoDB Database

### Steps

```bash
git clone <repository-url>
cd spring-boot-ecommerce
mvn clean install
mvn spring-boot:run
```

---

## 🏁 Conclusion

This project demonstrates:

* Strong backend fundamentals
* Secure API development
* Real-world system design
* Clean, maintainable code
* Industry-ready Spring Boot skills

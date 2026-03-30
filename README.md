# Smart Inventory & Order Management System

A production-style backend application built using **Spring Boot 3** that manages products, inventory, and order processing with strict stock validation and reporting capabilities.

This project focuses on clean architecture, transactional integrity, performance optimization using caching, and containerized deployment.

---

## 🚀 Tech Stack

* Java 17+
* Spring Boot 3.5.x
* Spring Data JPA (Hibernate)
* MySQL
* Spring Cache
* Spring Actuator
* OpenAPI (Swagger)
* Mockito & JUnit
* Docker

---

## 📌 Features

### ✅ Product Management

* Add, update, delete products
* Pagination & sorting
* Cached product listing
* Cache eviction on create/update/delete

### ✅ Category Management

* Create and retrieve categories

### ✅ Order Management

* Place order with strict stock validation
* Prevent overselling
* Transactional order processing
* Automatic stock deduction
* Order retrieval by ID

### ✅ Reporting APIs

* Low stock products
* Low order report
* Daily order report

### ✅ Additional Enhancements

* API versioning (`/api/v1/...`)
* Global exception handling
* DTO-based request/response structure
* Structured logging
* Environment-specific configurations using Spring Profiles
* Monitoring using Spring Actuator
* Dockerized deployment

---

## 🧠 Core Business Logic

* If requested quantity exceeds available stock, the system throws `OutOfStockException`
* Order placement is wrapped in `@Transactional` to ensure atomic database operations
* If any step fails, the entire transaction is rolled back
* Caching is applied to product listing with proper eviction strategy

---

## 📂 Project Structure

```
com.product.inventory
│
├── controller
├── service
│   └── impl
├── repository
├── entity
├── dto
├── exception
├── response
└── util
```

---

## 🔍 API Documentation

Swagger UI:

```
http://localhost:8080/swagger-ui/index.html
```

Actuator Endpoints:

```
/actuator/health
/actuator/metrics
```

---

## 🐳 Running with Docker

Build the image:

```
docker build -t inventory-app .
```

Run the container:

```
docker run -p 8080:8080 inventory-app
```

---

## 🧪 Testing

Unit testing implemented using:

* Mockito
* JUnit

Test coverage includes:

* Order placement logic
* Product creation
* Controller layer testing

---

## 📈 Why This Project?

This project demonstrates:

* Clean layered architecture
* Real-world transactional handling
* Performance optimization using caching
* Structured logging
* Production readiness with Docker and Actuator
* Business-level reporting APIs

---

## 🔮 Future Enhancements

* Authentication & Authorization (Spring Security + JWT)
* Redis-based distributed caching
* Load testing & performance tuning

---

## 👨‍💻 Author

Subham Mahakud

---

This project was built to simulate real-world backend system behavior with a focus on correctness, performance, and maintainability.

# Product Service API

## Overview

This project is a RESTful API for managing products.
It was developed as part of a technical assessment for **Otto Group**.

The service allows users to create, update, retrieve, and delete products.

---

# Tech Stack

* Java 21
* Spring Boot 4.0.3
* Spring Data JPA
* Hibernate
* H2 / PostgreSQL (configurable)
* Maven
* Swagger / OpenAPI
* JUnit + Mockito
* Spring Cache

---

# Features

* Create Product
* Get Product by ID
* List All Products
* Update Product
* Delete Product
* Exception Handling
* Caching Support
* Swagger API Documentation
* Unit Tests

---

# Project Structure

```
src/main/java/com/otto/product

controller
service
service/impl
repository
entity
dto
exception
```

---

# API Endpoints

| Method | Endpoint       | Description       |
| ------ | -------------- | ----------------- |
| POST   | /products      | Create product    |
| GET    | /products      | Get all products  |
| GET    | /products/{id} | Get product by ID |
| PUT    | /products/{id} | Update product    |
| DELETE | /products/{id} | Delete product    |

---

# Example Request

### Create Product

POST `/products`

```
{
  "name": "Gaming Laptop",
  "description": "High performance laptop for gaming",
  "price": 1299.99,
  "available": true
}
```

---

# Error Handling

Custom exception handling is implemented using:

* `ProductNotFoundException`
* `GlobalExceptionHandler`

```

---

# Caching

Caching is implemented using Spring Cache.

| Method  | Cache Annotation |
| ------- | ---------------- |
| getById | @Cacheable       |
| update  | @CachePut        |
| delete  | @CacheEvict      |


```
products
```

---

# Running the Application

Clone the repository:

```
git clone https://github.com/your-repo/product-service.git
```

Build the project:

```
mvn clean install
```

Run the application:

```
mvn spring-boot:run
```

The service will start at:

```
http://localhost:8080
```

---

# API Documentation

Swagger UI is available at:

```
http://localhost:8080/swagger-ui/index.html
```

---

# Testing

Unit tests are implemented using:

* JUnit
* Mockito

Run tests using:

```
mvn test
```

---

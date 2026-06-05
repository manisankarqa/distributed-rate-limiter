# Distributed API Rate Limiter

A Distributed API Rate Limiter built using Spring Boot, Redis, MySQL, and Docker.

## Features

- Dynamic Rate Limit Configuration
- API Key Based Rate Limiting
- Premium User Support
- Internal Service Whitelisting
- Redis Based Distributed Counters
- Redis Fallback Logic
- Monitoring Metrics API
- Global Exception Handling
- Swagger Documentation
- Docker Redis Integration

## Tech Stack

- Java 17
- Spring Boot 3
- Spring Data JPA
- Spring Data Redis
- MySQL
- Docker
- Swagger/OpenAPI

## APIs

### Rate Limit Config APIs

- GET /rate-limit/config
- POST /rate-limit/config
- PUT /rate-limit/config/{id}
- DELETE /rate-limit/config/{id}

### Protected APIs

- GET /api/products
- POST /api/orders

### Monitoring

- GET /metrics

## Swagger

http://localhost:8080/swagger-ui/index.html

## Author

Manisankar
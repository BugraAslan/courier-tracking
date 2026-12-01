# Courier Tracking Application

A simple courier Tracking platform implemented with a monolith architecture using Spring Boot.


## Architecture

| Operation | Responsibility |
|----------|----------------|
| courier | geolocation post, list and details |
| store | list and details |
| store entrance | entrance details |

```
                +--------------------+
                |   Client / REST    |
                +---------+----------+
                          |
        +-----------------+-----------------+
        |                                   |
+-------------------+             +-------------------+
|   v1/courier                       v1/stores  |
+-------------------+             +-------------------+

---

# Technologies

- Java 21
- Spring Boot 4
- MongoDB
- Redis
- Kafka
- Docker compose
- Circuit Breaker (Resilience4j)
- Grafana - Loki - Tempo
- Swagger UI
- JUnit
- Mockito
- Maven

---

# Endpoints

## Couriers

Responsible for:

- GET v1/couriers -> courier list 
- POST v1/couriers -> sent geolocation
- GET v1/couriers/{courierId} -> courier detail

---

## Stores

Responsible for:

- GET v1/stores -> store list
- GET v1/stores/entrance/detail -> entrance detail

---

# Event Driven

Kafka is used for courier total distance and store entrance record process.

Example flow

```
Geolocation saved! 
      |
      v
Kafka CourierLocationEvent
      |
      v
Kafka Listener: Calculating total distance, recording store entrances
```

---

# Idempotency

Store entrance operations are idempotent.

Duplicate requests are prevented using transaction records.
Using kafka key, mongo unique index, outbox inbox pattern, status control.

---

# Features

- Courier and store initializer
- Courier querying
- Store and entrance querying
- Total travel distance calculating with Haversine formula
- Store entrance calculating
- Retry and circuit breaker mechanism
- Global exception and success handling
- Traces, warning, info, error logging
- Validation
- Unit tests

---

# Testing

The project includes

- Unit Tests
- Mockito
- JUnit 5

---

# Logging

Each request is assigned a trace id, displayer Grafana.

---

# Future Improvements

- API Gateway
- OAuth2 / JWT
- Distributed Tracing
- Microservices
- Kubernetes

---

# Author

Buğra Aslan

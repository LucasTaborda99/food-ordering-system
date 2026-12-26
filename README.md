# Food Ordering System

A backend food ordering platform built with **Java 17 and Spring Boot**, designed to explore modern software architecture, domain-driven design, and event-driven microservices.

The project focuses on building maintainable, scalable, and loosely coupled services using **Clean Architecture, Hexagonal Architecture, and Domain-Driven Design (DDD)**, while exploring advanced distributed systems patterns and AI integration.

## Overview

The goal of this project is to develop a food ordering platform where independent services collaborate to handle the order lifecycle, including order creation, customer management, payment processing, and restaurant approval.

The architecture is designed around clear boundaries, business-driven design, and asynchronous communication, allowing individual services to evolve independently.

## Architecture & Engineering Principles

- **Clean Architecture:** Business logic remains independent of frameworks, databases, and external services.
- **Hexagonal Architecture (Ports & Adapters):** External dependencies are accessed through well-defined interfaces.
- **Domain-Driven Design (DDD):** Business rules are modeled using entities, value objects, aggregates, domain services, and domain events.
- **Microservices Architecture:** Business capabilities are organized into independent services.
- **Event-Driven Architecture:** Services communicate through asynchronous events.
- **Separation of Concerns:** Each layer has clearly defined responsibilities.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 17 | Main programming language |
| Spring Boot 4 | Application framework |
| Maven | Dependency and build management |
| Spring Data JPA | Data persistence |
| PostgreSQL | Relational database |
| Apache Kafka | Asynchronous messaging |
| Docker | Containerization |
| Spring AI | Generative AI integration |
| Ollama | Local LLM execution |
| OpenAI | Hosted LLM integration |
| Kubernetes | Container orchestration |

## Project Structure

```text
food-ordering-system/
│
├── common/
│   └── common-domain/
│
├── docs/
│   └── Architecture Decision Records
│
├── order-service/
│   ├── order-domain/
│   │   ├── order-domain-core/
│   │   └── order-application-service/
│   │
│   ├── order-dataaccess/
│   ├── order-messaging/
│   ├── order-application/
│   └── order-container/
│
├── pom.xml
└── README.md
```

### Architectural Layers

**Domain Core**
- Entities and aggregates.
- Value objects.
- Domain services.
- Domain events.
- Business rules and validations.

**Application Service**
- Input and output ports.
- Application services and use cases.
- Command handlers.
- Application DTOs.
- Coordination of domain operations.

**Secondary Adapters**
- Database access.
- Message publishing.
- External AI integrations.

**Application / Container**
- Application entry points.
- Dependency injection.
- Infrastructure configuration.

## Implemented Features

- [x] Maven multi-module project structure.
- [x] Shared `common-domain` module.
- [x] Order Service domain foundation.
- [x] Domain modeling using DDD principles.
- [x] Entities, value objects, and domain services.
- [x] Domain events.
- [x] Clean and Hexagonal Architecture foundations.
- [x] Input and output port definitions.
- [x] Order application service.
- [x] Order creation command handler.
- [x] Order creation helper and application DTOs.
- [x] Customer and restaurant validation during order creation.
- [x] Repository abstractions and persistence integration.
- [x] Order creation workflow and payment request event publishing.
- [x] Initial AI integration design through the `OrderNoteInterpreter` output port.
- [x] `OrderPreferences` structured domain value object.

## Roadmap

### 1. Complete the Microservices Architecture

- [ ] Customer Service.
- [ ] Payment Service.
- [ ] Restaurant Service.
- [ ] Complete inter-service communication.
- [ ] Define service boundaries and responsibilities.

### 2. Distributed Systems & Messaging

- [ ] Complete event-driven communication using Apache Kafka.
- [ ] Implement the Saga Pattern for distributed transactions.
- [ ] Implement the Outbox Pattern for reliable event publishing.
- [ ] Explore Change Data Capture (CDC) with Debezium.
- [ ] Implement CQRS where appropriate.
- [ ] Improve fault tolerance and consistency across services.

### 3. Generative AI Integration

Implement an AI-powered Order Note Interpreter to transform natural language customer instructions into structured order preferences.

**Customer input:**

> "Please remove the onions, add extra cheese, make it very spicy, and leave the order at the front desk."

**Expected structured output:**

```json
{
  "removeIngredients": ["onions"],
  "addIngredients": ["extra cheese"],
  "spiceLevel": "VERY_SPICY",
  "specialInstructions": null,
  "deliveryInstructions": "Leave the order at the front desk."
}
```

Planned implementation:

- [x] Define AI output port in the application layer.
- [x] Define the `OrderPreferences` value object.
- [ ] Implement the AI secondary adapter using Spring AI.
- [ ] Integrate OpenAI models.
- [ ] Integrate local models using Ollama.
- [ ] Implement reusable prompt templates.
- [ ] Apply system prompts and guardrails.
- [ ] Implement structured output.
- [ ] Explore Spring AI Advisors.
- [ ] Compare proprietary and open-source models based on cost, latency, and reliability.

**Architectural goal:** Keep AI frameworks and model providers isolated from the core business logic through Ports and Adapters.

### 4. Testing & Quality

- [x] Unit testing foundations.
- [x] Mockito-based dependency mocking.
- [ ] Expand domain unit test coverage.
- [ ] Application service integration tests.
- [ ] Test event-driven workflows.
- [ ] AI response validation and evaluation.

### 5. Containerization & Deployment

- [ ] Containerize all microservices.
- [ ] Set up a local Kubernetes environment.
- [ ] Deploy services to Kubernetes.
- [ ] Configure PostgreSQL and Kafka within the cluster.
- [ ] Explore Helm charts.
- [ ] Deploy the application to Google Kubernetes Engine (GKE).

## Engineering Focus

- Designing boundaries between domain and infrastructure.
- Managing dependencies in a multi-module Maven project.
- Building loosely coupled services.
- Handling distributed transactions and eventual consistency.
- Designing reliable asynchronous communication.
- Integrating AI without compromising architectural boundaries.
- Comparing cloud-hosted and locally deployed LLMs.
- Improving maintainability, testability, and scalability.

## Current Status

**In Development**

The current focus is on the Order Service, domain modeling, application use cases, and the foundations for AI integration. Distributed patterns, additional services, and Kubernetes deployment are part of the upcoming development roadmap.

---

**Author:** [Lucas Taborda](https://github.com/LucasTaborda99)

**Repository:** [food-ordering-system](https://github.com/LucasTaborda99/food-ordering-system)
# FYNXT Trading API

Backend trading and portfolio management system built using Java 21, Spring Boot 4, and PostgreSQL.

all files is in the main branch.

---

# Tech Stack

- Java 21
- Spring Boot 4.0.6
- PostgreSQL
- Maven
- Spring Data JPA
- JUnit 5
- Testcontainers

---

# Features

- Place BUY/SELL orders
- Fill or cancel orders
- Portfolio management

---

# Business Rules

- Maximum 3 pending orders per trader
- SELL order requires sufficient holdings
- Only PENDING orders can be filled
- Only PENDING orders can be cancelled

---

# Database Setup

- Create PostgreSQL database:

CREATE DATABASE fynxt_trading;

Update database credentials in src/main/resources/application.yml

---

- Build project:

  mvn clean package

- Run application:

  mvn spring-boot:run

- Application URL:

  http://localhost:8080

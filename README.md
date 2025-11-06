# J.P. Morgan Midas Core - Banking Microservice

A Spring Boot microservice project simulating real-world fintech transaction processing, developed as part of the J.P. Morgan Software Engineering Virtual Experience.

## Project Overview

Midas Core is a distributed banking system that handles financial transactions, integrates with external incentive APIs, and provides RESTful endpoints for account balance queries.

## Technologies Used

- **Backend:** Java, Spring Boot
- **Messaging:** Apache Kafka
- **Database:** JPA/Hibernate with H2 (in-memory)
- **API Integration:** REST Client, JSON
- **Testing:** JUnit, Automated Integration Tests

## Features

✅ Event-driven transaction processing via Kafka  
✅ Secure account balance management  
✅ External API integration for automated rewards  
✅ RESTful API for real-time balance queries  
✅ Comprehensive unit and integration tests  

## Tasks Completed

1. **Task 1:** Project setup and architecture exploration
2. **Task 2:** Kafka listener implementation for distributed transactions
3. **Task 3:** Business logic for secure transaction processing
4. **Task 4:** Incentive API integration and validation
5. **Task 5:** REST endpoint for user balance queries

## Running the Project

1. Clone the repository
2. Run the Incentive API (separate service)
3. Build the project: `mvn clean install`
4. Run Midas Core: `mvn spring-boot:run`
5. Run tests: `mvn test`

## API Endpoints

- **GET** `/balance?userId={id}` - Retrieve user balance

## Author

**Sathvik**  
Computer Science and Engineering Student  
[LinkedIn](https://www.linkedin.com/in/sathvik2903)

---

*Completed as part of the J.P. Morgan Software Engineering Virtual Experience Program.*

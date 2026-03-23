# Microservices-learning

This repository demonstrates the basics of microservices architecture using Spring Boot.

---

## Day 1 - User Service

Created a basic user-service as an independent microservice.

## Features

- User Registration API
- User Login API
- In-memory data storage (no database)
- Runs on a separate port (8081)

---

## Project Structure

microservices-demo/
│
├── README.md
│
└── user-service/

---

## APIs

🔹 Register User

POST "/users/register"

🔹 Login User

POST "/users/login"

---

## Tech Stack

- Java
- Spring Boot
- Lombok

---

## How to Run

1. Navigate to "user-service"
2. Run the Spring Boot application
3. Access APIs at:
   http://localhost:8081

---

## Learning Outcome

- Understood how to create an independent microservice
- Learned separation from monolithic architecture
- Built basic REST APIs in a standalone service

---

## Next Steps

- Add product-service
- Implement inter-service communication
- Introduce API Gateway

---
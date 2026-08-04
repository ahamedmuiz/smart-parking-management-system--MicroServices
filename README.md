# Smart Parking Management System (SPMS)

This repository contains the backend implementation for a Smart Parking Management System, built using a modern microservices architecture. This project was developed as part of the ITS1114 – Advanced API Development coursework.


## 🏗 Architecture Overview

The system is designed as a multi-module Maven project, consisting of infrastructure services and distinct business domain microservices communicating via an API Gateway.

### Infrastructure Services
* **Config Server:** Centralized configuration management for all microservices.
* **Service Registry (Eureka Server):** Discovery server running on port `8761`. All microservices register here to enable dynamic routing and load balancing.
* **API Gateway:** Built with Spring Cloud Gateway MVC (port `8080`). Acts as the single entry point to the system, routing incoming REST API requests to the appropriate backend services.

### Business Microservices
* **Parking Space Service:** Manages parking availability, zones, and pricing. (Port `8081`)
* **Vehicle Service:** Handles vehicle registration, user assignment, and simulates entry/exit status. (Port `8082`)
* **User Service:** Manages user profiles and roles. (Port `8083`)
* **Payment Service:** Processes billing and maintains transaction history. (Port `8084`)

## 💻 Technology Stack
* **Java:** 17
* **Framework:** Spring Boot 4.1.0
* **Microservices Tools:** Spring Cloud 2025.1.2 (Netflix Eureka, Cloud Gateway MVC, Config)
* **Database:** MySQL
* **ORM:** Spring Data JPA / Hibernate
* **Build Tool:** Maven

## ⚙️ Prerequisites & Setup

Ensure you have Java 17, Maven, and MySQL installed on your machine.

### 1. Database Configuration
Before running the application, you must create the dedicated databases for each microservice. Open your MySQL terminal or Workbench and execute the following commands:

```sql
CREATE DATABASE spms_parking_db;
CREATE DATABASE spms_vehicle_db;
CREATE DATABASE spms_user_db;
CREATE DATABASE spms_payment_db;


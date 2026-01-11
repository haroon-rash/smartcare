# SmartCare Hospital Management System (HMS)

**SmartCare HMS** is an enterprise-grade, offline-first, microservices-based Hospital Management System developed using **Java 17** and **Spring Boot 3**. Designed effectively for scalability and maintainability, it employs a **Domain-Driven Design (DDD)** approach and leverages **Spring Cloud** for distributed system patterns.

## 🚀 Key Features

*   **Microservices Architecture:** Independently deployable services for high scalability.
*   **Event-Driven Communication:** Asynchronous communication using **Apache Kafka** for reliable data consistency (e.g., between Appointment and Notification services).
*   **Centralized Configuration & Discovery:** Uses **Netflix Eureka** for service discovery and **Spring Cloud Gateway** for centralized routing and load balancing.
*   **Security:** Centralized **Authentication & Authorization** (Auth Service) ensuring secure access across all modules.
*   **Dockerized Deployment:** Full containerization support with **Docker** and **Docker Compose** for easy setup.
*   **Resilience:** Fault-tolerant design with necessary circuit breakers and retry mechanisms.

## 🏗️ System Architecture

The system is composed of the following core microservices:

### Infrastructure Services
*   **Discovery Server (Eureka):** Acts as a service registry where all microservices register themselves.
*   **API Gateway (Spring Cloud Gateway):** The single entry point for all client requests, handling routing, cross-cutting concerns (security, monitoring), and load balancing.

### Domain Services
*   **Auth Service:** Manages user authentication (JWT-based) and authorization.
*   **Patient Service:** Handles patient registration, demographics, and medical history management.
*   **Doctor Service:** Manages doctor profiles, simple scheduling, and specialization details.
*   **Appointment Service:** Orchestrates appointment booking flows, publishing events to Kafka upon status changes.
*   **EMR Service (Electronic Medical Records):** specialized service for managing digital clinical records.
*   **Pharmacy Service:** Manages inventory, prescriptions, and medicine dispensing.
*   **Lab Service:** Handles laboratory test requests, results processing, and integration with diagnostic equipment simulations.
*   **Billing Service:** Manages generating invoices, payment processing, and insurance claims.
*   **Reporting Service:** specific service for analytics and generating diverse hospital reports.
*   **Notification Service:** Listens to Kafka events to send SMS/Email notifications (e.g., Appointment Confirmed).

## 🛠️ Technology Stack

*   **Language:** Java 17
*   **Framework:** Spring Boot 3.2.3
*   **Microservices:** Spring Cloud (Netflix Eureka, Gateway, OpenFeign)
*   **Messaging:** Apache Kafka, Zookeeper
*   **Database:** PostgreSQL (with distinct databases per service)
*   **Build Tool:** Maven
*   **Containerization:** Docker, Docker Compose
*   **Tools:** Lombok, Actuator (Monitoring)

## 🏁 Getting Started

### Prerequisites
*   **Java 17+**
*   **Maven 3.8+**
*   **Docker & Docker Compose**

### Running the Application

1.  **Clone the Repository**
    ```bash
    git clone https://github.com/yourusername/smartcare-hms.git
    cd smartcare-hms
    ```

2.  **Start Infrastructure (Database, Kafka, Discovery)**
    ```bash
    docker-compose up -d
    ```
    *   This spins up PostgreSQL, Zookeeper, Kafka, and pgAdmin.

3.  **Build the Project**
    ```bash
    mvn clean install -DskipTests
    ```

4.  **Run Microservices**
    You can run each service via your IDE or command line. Ensure **Discovery Server** starts first, followed by **API Gateway**, and then the other services.
    ```bash
    java -jar discovery-server/target/*.jar
    java -jar api-gateway/target/*.jar
    # ... start other services
    ```

### 🔌 API Endpoints (Quick Reference)

The API Gateway is exposed at `http://localhost:8080`.

| Service | Route | Description |
| :--- | :--- | :--- |
| **Patient** | `/api/patients` | Patient CRUD operations |
| **Doctor** | `/api/doctors` | Doctor management |
| **Appointment** | `/api/appointments` | Book/Cancel appointments |
| **Auth** | `/api/auth` | Login and Token generation |

## 📜 License

Private Project. All rights reserved.

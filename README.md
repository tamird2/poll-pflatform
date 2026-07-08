# Multi-Question Poll & Survey Platform

A production-grade, enterprise-layered web application built with Spring Boot that enables users to design multi-question polls, manage invitations, and analyze real-time aggregated data. The project emphasizes clean code principles, strict architectural separation, and data privacy.

---

## 🏗️ Architectural Overview

The backend strictly implements a **Spring Layered Architecture** to enforce the Single Responsibility Principle (SRP) and ensure high maintainability. Data mutation and retrieval strictly utilize **Data Transfer Objects (DTOs)** to abstract the database schema from the presentation layer.

```text
[Client / UI] ──> [Controllers] ──> [Services] ──> [Repositories] ──> [Database]
                         │              │
                         └───( DTOs )───┘
📦 Key Domain Components
AppUser: Manages user lifecycles, authentication contexts, and account teardown workflows.

Poll: The domain's aggregate root, managing a composite lifecycle of dynamic Question models.

Participation: Captures structured user submissions, mapping granular Answer payloads back to respective poll configurations.

Separation of Concerns: Each core domain entity is decoupled into its own dedicated Service and Repository layer to eliminate tight coupling.

🚀 Key Features & Implementations
Complex Form Handling: Supports dynamic multi-question forms, including native, browser-optimized Date Questions.

Data Privacy & Compliance: Features an Anonymous Polls toggle, allowing surveys to collect data without persisting user identity or session tracking.

Self-Service Account Offboarding: Implements an automated user unregistration system, accessible via the navigation UI, which safely handles data cascading and profile deletion.

Streamlined API Design: Consolidates access points into two high-cohesion controllers (AppUserController and PollController) to simplify API routing.

🛠️ Tech Stack
Backend: Java, Spring Boot (Spring MVC, Spring Data JPA)

Frontend: HTML5, CSS3, JavaScript, Bootstrap

Database: H2 / PostgreSQL

Tools: Git, Maven, IntelliJ IDEA

📦 Getting Started
Prerequisites
Java JDK 17 or higher

Maven 3.6+

Installation & Run
Clone the repository:

Bash
git clone [https://github.com/tamird2/poll-pflatform.git](https://github.com/tamird2/poll-pflatform.git)
cd poll-pflatform
Build and execute:

Bash
mvn clean install
mvn spring-boot:run
The application will be accessible locally at http://localhost:8080.

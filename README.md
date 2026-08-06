# E-Commerce Backend System

A robust and scalable E-Commerce Backend Rest API built from scratch during the summer bootcamp. This project demonstrates enterprise-level architecture, relational database management, data validation, and modern security implementations.

## 🚀 Tech Stack & Tools
- **Language:** Java 17
- **Framework:** Spring Boot 3.x
- **Build Tool:** Gradle
- **Database:** MySQL
- **ORM:** Spring Data JPA / Hibernate
- **Security:** Spring Security & JSON Web Token (JWT)
- **Utilities:** Lombok, Jakarta Validation

## 🏗️ Architectural Layers
The project follows a clean, decoupled layered architecture:
- `model`: Maps Java objects to MySQL database tables with standard auditing (`BaseEntity`).
- `dto`: Restricts direct database exposure via Request/Response Data Transfer Objects.
- `repository`: Abstracts data access logic using Spring Data JPA.
- `service`: Handles precise business rules, transactions (`@Transactional`), and logical workflows.
- `controller`: Exposes endpoints outward through RESTful API design.
- `config`: Handles security filters (`JwtAuthenticationFilter`) and custom bean configurations.

## 🔒 Implemented Features
1. **Product CRUD:** Full capability to manage product inventory.
2. **User Management:** Secure user registration with **BCrypt** password hashing and request validation.
3. **Cart & CartItems System:** Complex relational logic (`@OneToOne`, `@OneToMany`, `@ManyToOne`) managing unique user shopping carts and multi-item listings.
4. **Order Processing:** Safe order execution that verifies availability, updates stock levels under data integrity controls, and flushes shopping carts upon success.
5. **JWT Authentication:** Strict authorization filter that secures vital endpoints from unauthorized requests.
6. **Global Exception Handling:** A centralized `@RestControllerAdvice` component providing structured error outputs to clean up user experience.

## 🛠️ How to Run
1. Clone this repository.
2. Setup a local MySQL schema named `ecommerce_db`.
3. Configure your database username and password inside `src/main/resources/application.yaml`.
4. Run the project through your preferred IDE or using `./gradlew bootRun`.
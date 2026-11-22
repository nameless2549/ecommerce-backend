# 🛒 Java E-Commerce Backend REST API

A fully functional, enterprise-grade e-commerce backend system built from scratch using **Java 17** and **Spring Boot**. This project focuses on scalable layered architecture, transactional data integrity, and stateless API security.

---

## 🚀 Key Features

* **Stateless Authentication & Authorization:** Secured REST endpoints using **Spring Security** and **JSON Web Tokens (JWT)** to manage user sessions and block unauthorized access.
* **Relational Database Modeling:** Engineered complex entity relationships (`@OneToOne`, `@OneToMany`, `@ManyToOne`) with **Spring Data JPA / Hibernate** to synchronize user profiles, shopping carts, and order histories.
* **Transactional Inventory Control:** Implemented real-time stock validation and automated inventory deduction inside `@Transactional` service layers to prevent overselling during checkout.
* **Global Exception Handling & Validation:** Integrated input validation via **Jakarta Validation** constraints and built a centralized `@RestControllerAdvice` handler for clean, standardized JSON error responses.

---

## 🛠️ Tech Stack

* **Language:** Java 17
* **Framework:** Spring Boot, Spring Security, Spring Data JPA
* **Database:** MySQL
* **Security:** JWT (JSON Web Token)
* **Build Tool:** Gradle
* **Utilities:** Lombok, Jakarta Validation, Git

---

## 🏗️ Architecture

The application follows a clean, layered architecture to ensure separation of concerns and maintainability:
* **Controller Layer:** Handles incoming HTTP requests, DTO mapping, and input validation.
* **Service Layer:** Contains core business logic, inventory checks, and transaction management (`@Transactional`).
* **Repository Layer:** Manages database interactions using Spring Data JPA.
* **Security Layer:** Custom JWT filters and Spring Security configurations.

---

## ⚙️ Getting Started

### Prerequisites
* JDK 17 or higher
* MySQL 8.0+
* Gradle

### Installation & Setup

1. **Clone the repository:**
   ```bash
   git clone https://github.com
   cd ecommerce-backend
   ```

2. **Configure the database:**
   Create a MySQL database and update `src/main/resources/application.properties` (or `.yml`) with your credentials:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce_db
   spring.datasource.username=your_mysql_username
   spring.datasource.password=your_mysql_password
   jwt.secret=your_jwt_secret_key
   ```

3. **Build and run the application:**
   ```bash
   ./gradlew bootRun
   ```

---

## 📌 API Endpoints Overview

| Method | Endpoint | Description | Access |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/auth/register` | Register a new user | Public |
| `POST` | `/api/auth/login` | Authenticate user & get JWT | Public |
| `GET` | `/api/products` | Retrieve all products | Public |
| `POST` | `/api/cart/add` | Add item to user's cart | Authenticated |
| `POST` | `/api/orders/checkout` | Place order & update stock | Authenticated |

*(Note: Update the endpoint paths above to match your exact controller mappings.)*

---

## 👨‍💻 Author

**Firudin Mammadov**
* GitHub: [@firudinmammadov](https://github.com)
* Email: fmemmedov21@std.beu.edu.az

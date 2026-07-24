# 📚 Library Management System API

A Spring Boot RESTful API for managing library operations including authentication, inventory management, borrowing workflows, and audit logging.

---

## 🛠️ Tech Stack & Tools

- **Core Framework:** Java 17, Spring Boot 3
- **Database & ORM:** PostgreSQL, Spring Data JPA, Hibernate
- **Security & Auth:** Spring Security, JWT (JSON Web Tokens)
- **DTO Mapping & Code Generation:** MapStruct, Lombok
- **Build Tool:** Maven
- **Documentation & Testing:** Swagger OpenAPI, Postman

---

## ✨ Key Features

### 🔒 1. Authentication & Authorization
- User Registration with predefined system roles.
- Secure Login returning JWT tokens.
- **Role-Based Access Control (RBAC):**
    - `ADMIN`: Full system control & administrative access.
    - `LIBRARIAN`: Manages inventory, members, and borrowing operations.
    - `STAFF`: View-only and basic operational actions.

---

### 📖 2. Inventory & Domain Management
- **Book Management:** CRUD operations with Soft Delete support where applicable.
- **Book Copy Tracking:** Tracks individual physical copies by status (`AVAILABLE`, `BORROWED`, `LOST`, `DAMAGED`).
- **Metadata Entities:** Complete CRUD for Authors, Categories, and Publishers.
- **Member Management:** Comprehensive library member profiles.

---

### 🔄 3. Borrowing System
Handles complete lifecycle of borrowing and returning books with custom business rules:
- Prevents borrowing unavailable or damaged copies.
- Updates copy status to `BORROWED` or back to `AVAILABLE` upon return.
- Rejects duplicate returns via custom business exceptions.
- Tracks historical records per member.

---

### 📝 4. Audit Logging
Automated tracking for administrative transparency:
- Logs user action types (`CREATE`, `UPDATE`, `DELETE`).
- Stores target entity names and entity IDs.
- Keeps exact timestamps and operational details.

---

## 🏗️ Architecture & Best Practices

The system is built following a clean Layered Architecture:

Presentation Layer (Controller) ➔ Business Logic Layer (Service) ➔ Persistence Layer (Repository) ➔ PostgreSQL Database

- **SOLID Principles:** High cohesion and loose coupling.
- **DTO Pattern:** Clean separation between database entities and API payload specs.
- **Global Exception Handling:** Standardized error responses across all controllers.

---

## 📂 Repository Structure

src/main/java/com/library/librarymanagementsystem
├── controller
├── service
├── repository
├── entity
├── dto
├── mapper
├── security
├── exception
└── config

---

## 💡 System Assumptions

- Each physical copy has a unique barcode.
- A member may borrow multiple books simultaneously.
- Only `AVAILABLE` copies can be borrowed.
- `LOST` or `DAMAGED` copies cannot be borrowed.
- Returning an already returned copy is rejected.
- ISBN is unique per book edition.

---

## 🗄️ Database Design & ERD

### Entity Relationships
- **Book** ➔ Belongs to **Publisher** *(Many-to-One)*
- **Book** ➔ Belongs to **Authors** & **Categories** *(Many-to-Many)*
- **Book** ➔ Has multiple **Book Copies** *(One-to-Many)*
- **Member** ➔ Has multiple **Borrow Records** *(One-to-Many)*

### ERD Diagrams
- **Image:** `docs/ERD.png`
- **PDF Version:** `docs/ERD.pdf`

---

## 🚀 Getting Started

### Prerequisites
- Java 17 or higher
- Maven 3.8+
- PostgreSQL instance running locally or on cloud

### Database Setup
Update your configuration in `src/main/resources/application.properties`:

spring.datasource.url=jdbc:postgresql://localhost:5432/library_db
spring.datasource.username=your_postgres_username
spring.datasource.password=your_postgres_password
spring.jpa.hibernate.ddl-auto=update

### Run Application

Using Maven:
mvn spring-boot:run

The server will start at: http://localhost:8080

---

## 🧪 API Documentation & Postman Collection

### 1. Interactive Swagger UI
Explore and test endpoints live at:  
http://localhost:8080/swagger-ui/index.html

### 2. Ready-to-Use Postman Collection
A pre-configured Postman collection containing all updated API requests, environment variables (`{{baseUrl}}`), and auto-saving JWT Token scripts is included in the project:

📁 **Location in Repository:**  
`postman/library_collection.json`

#### How to use in Postman:
1. Open Postman ➔ Click **Import**.
2. Select the `postman/library_collection.json` file from your local repository folder.
3. Run **Register User** & **Login User** under the `Authentication` folder.
4. The JWT Token will automatically populate in your collection variables and authenticate subsequent requests!

---

## 🔮 Future Enhancements
- Pagination, Sorting, and Filtering support on List endpoints.
- Automated Audit Logging using Spring AOP (Aspect-Oriented Programming).
- Comprehensive Unit & Integration Test coverage using JUnit 5 & Mockito.
- Automated email reminders for overdue books.
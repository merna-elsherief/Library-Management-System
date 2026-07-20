# Library Management System

A Spring Boot REST API for managing a library system including books, authors, categories, publishers, members, borrowing operations, authentication and auditing.

---

## Technologies

- Java 17
- Spring Boot 3
- Spring Data JPA
- Hibernate
- PostgreSQL
- Spring Security
- JWT Authentication
- MapStruct
- Lombok
- Maven
- Swagger OpenAPI

---

## Features

### Authentication & Authorization
- User registration
- User login
- JWT based authentication
- Role-based authorization

Available roles:
- ADMIN (Full Access & User Management)
- LIBRARIAN (Manage Books, Members & Borrowing)
- STAFF (View & Basic Operations)

---

### Book Management
- Create books
- Update books
- Retrieve books
- Delete books using Soft Delete

---

### Book Copy Management
Manage physical copies of books.
Copy statuses:
- AVAILABLE
- BORROWED
- LOST
- DAMAGED

---

### Author Management
- Create authors
- Update authors
- Retrieve authors
- Delete authors

---

### Category Management
- Create categories
- Update categories
- Retrieve categories
- Delete categories

---

### Publisher Management
- Create publishers
- Update publishers
- Retrieve publishers
- Delete publishers

---

### Member Management
- Create members
- Update member information
- Retrieve members
- Delete members

---

### Borrowing System
Manage book borrowing operations.
Borrow statuses:
- BORROWED
- RETURNED
- OVERDUE

Features:
- Borrow books (Validates copy availability)
- Return books
- Track member borrowing history

---

### Audit Logging
The system automatically stores audit records containing:
- User who performed the action
- Action type (CREATE, UPDATE, DELETE)
- Entity name & Entity ID
- Timestamp & Details

---

## Database Design

### Main Entities
- User
- Book
- BookCopy
- Author
- Category
- Publisher
- Member
- BorrowRecord
- AuditLog

### Relationships
- Book belongs to one Publisher
- Book has many Authors
- Book has many Categories
- Book contains many Copies
- Member borrows Book Copies

---

## Running The Project

### Requirements
- Java 17+
- Maven
- PostgreSQL

### Database Configuration
Update your database credentials inside src/main/resources/application.properties:

spring.datasource.url=jdbc:postgresql://localhost:5432/library_db
spring.datasource.username=your_postgres_username
spring.datasource.password=your_postgres_password
spring.jpa.hibernate.ddl-auto=update

### Database ERD
The database entity relationship diagram:
![ERD](docs/ERD.png)

PDF version: [Download ERD PDF](docs/ERD.pdf)

### Run Application
Using Maven:
mvn spring-boot:run

Application runs on: http://localhost:8080

---

## API Documentation & Testing

### Swagger UI
Access the interactive API documentation at:
http://localhost:8080/swagger-ui/index.html

### Postman Collection
You can find the ready-to-import Postman Collection file in the project under:
/postman/library_collection.json

### Authentication Flow
1. Register User: POST /auth/register (Set role to ADMIN, LIBRARIAN, or STAFF)
2. Login: POST /auth/login
3. Token: Copy the generated JWT token from the response.
4. Authorize: Paste it into Swagger (Bearer Token) or let Postman handle it automatically.

---

## Project Structure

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

## Architecture & Design Principles

The project follows a Layered Architecture:
Controller Layer -> Service Layer -> Repository Layer -> Database

### Applied Concepts
- SOLID Principles
- DTO Pattern (Data Transfer Object)
- Repository Pattern
- Dependency Injection
- Clean Separation of Concerns

---

## Future Improvements
- Pagination and Sorting
- Advanced searching and filtering
- Automated audit using AOP (Aspect-Oriented Programming)
- Unit and Integration Testing (JUnit 5 & Mockito)
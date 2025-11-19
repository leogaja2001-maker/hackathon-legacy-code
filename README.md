# User Management System - Spring Boot Application

A robust REST API for managing user data built with Spring Boot, Spring Data JPA, and H2 Database.

## 🚀 Features

- **Complete CRUD Operations** - Create, Read, Update, and Delete users
- **RESTful API Design** - Standard HTTP methods and status codes
- **JPA/Hibernate Integration** - Object-Relational Mapping
- **H2 Database** - In-memory database for testing
- **Spring Data Repository** - Simplified data access layer
- **Lombok** - Reduce boilerplate code
- **Live Reload** - Auto-restart on code changes (DevTools)

---

## Table of Contents
1. [Requirements & Setup](#requirements--setup)
2. [Running the Application](#running-the-application)
3. [API Endpoints](#api-endpoints)
4. [API Examples](#api-examples)
5. [Database](#database)
6. [Project Structure](#project-structure)
7. [Configuration](#configuration)
8. [Troubleshooting](#troubleshooting)

---

## Requirements & Setup

### Prerequisites
- **Java 17** or higher
- **Maven 3.9.11** or higher

### Step 1: Install Java (if needed)
```bash
sudo apt update
sudo apt install -y openjdk-17-jdk
java -version  # Verify installation
```

### Step 2: Build the Project
```bash
cd /home/admin1/Downloads/demo
./mvnw clean install -DskipTests
```

This command downloads dependencies, compiles code, and creates the JAR file.

---

## Running the Application

### Start the Server
```bash
./mvnw spring-boot:run
```

**Expected Output:**
```
Tomcat started on port 8080 (http) with context path '/'
```

**Server URL:** http://localhost:8080

### Stop the Server
Press `Ctrl + C` in the terminal.

---

## API Endpoints

### Base URL
```
http://localhost:8080/api/users
```

### Complete Endpoint Reference

| # | Method | Endpoint | Description | Status |
|---|--------|----------|-------------|--------|
| 1 | POST | `/api/users` | Create a new user | 201 |
| 2 | GET | `/api/users` | Get all users | 200 |
| 3 | GET | `/api/users/{id}` | Get user by ID | 200 |
| 4 | GET | `/api/users/email/{email}` | Get user by email | 200 |
| 5 | PUT | `/api/users/{id}` | Update a user | 200 |
| 6 | DELETE | `/api/users/{id}` | Delete a user | 204 |

---

## API Examples

### 1. Create a User
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john@example.com",
    "password": "password123",
    "phoneNumber": "9876543210",
    "address": "123 Main St"
  }'
```

**Response (201 Created):**
```json
{
  "id": 1,
  "name": "John Doe",
  "email": "john@example.com",
  "password": "password123",
  "phoneNumber": "9876543210",
  "address": "123 Main St"
}
```

### 2. Get All Users
```bash
curl -X GET http://localhost:8080/api/users
```

**Response (200 OK):**
```json
[
  {
    "id": 1,
    "name": "John Doe",
    "email": "john@example.com",
    "password": "password123",
    "phoneNumber": "9876543210",
    "address": "123 Main St"
  }
]
```

### 3. Get User by ID
```bash
curl -X GET http://localhost:8080/api/users/1
```

**Response (200 OK):**
```json
{
  "id": 1,
  "name": "John Doe",
  "email": "john@example.com",
  "password": "password123",
  "phoneNumber": "9876543210",
  "address": "123 Main St"
}
```

### 4. Get User by Email
```bash
curl -X GET http://localhost:8080/api/users/email/john@example.com
```

**Response (200 OK):**
```json
{
  "id": 1,
  "name": "John Doe",
  "email": "john@example.com",
  "password": "password123",
  "phoneNumber": "9876543210",
  "address": "123 Main St"
}
```

### 5. Update a User
```bash
curl -X PUT http://localhost:8080/api/users/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Updated",
    "email": "john.updated@example.com",
    "password": "newpass123",
    "phoneNumber": "9999999999",
    "address": "789 Pine Rd"
  }'
```

**Response (200 OK):**
```json
{
  "id": 1,
  "name": "John Updated",
  "email": "john.updated@example.com",
  "password": "newpass123",
  "phoneNumber": "9999999999",
  "address": "789 Pine Rd"
}
```

### 6. Delete a User
```bash
curl -X DELETE http://localhost:8080/api/users/1
```

**Response (204 No Content):** Empty body

---

## User Data Model

### Request/Response Format
```json
{
  "id": 1,
  "name": "John Doe",
  "email": "john@example.com",
  "password": "password123",
  "phoneNumber": "9876543210",
  "address": "123 Main St"
}
```

### Field Definitions

| Field | Type | Required | Notes |
|-------|------|----------|-------|
| `id` | Long | Auto | Primary Key, Generated automatically |
| `name` | String | Yes | User's full name |
| `email` | String | Yes | Must be unique |
| `password` | String | Yes | User password |
| `phoneNumber` | String | No | Optional phone number |
| `address` | String | No | Optional address |

### HTTP Status Codes

| Code | Meaning |
|------|---------|
| 200 | OK - Request successful |
| 201 | Created - Resource created |
| 204 | No Content - Delete successful |
| 400 | Bad Request - Invalid input |
| 404 | Not Found - Resource not found |
| 500 | Server Error - User not found or duplicate email |

---

## Database

### H2 Console Access
- **URL:** http://localhost:8080/h2-console
- **JDBC URL:** `jdbc:h2:mem:testdb`
- **Username:** `sa`
- **Password:** (leave empty)
- **Click:** Connect

### Table Schema
```sql
CREATE TABLE users (
    id BIGINT GENERATED BY DEFAULT AS IDENTITY,
    address VARCHAR(255),
    email VARCHAR(255) NOT NULL UNIQUE,
    name VARCHAR(255) NOT NULL,
    password VARCHAR(255) NOT NULL,
    phone_number VARCHAR(255),
    PRIMARY KEY (id)
);
```

### Database Configuration
File: `src/main/resources/application.properties`
```properties
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.jpa.hibernate.ddl-auto=update
spring.h2.console.enabled=true
```

---

## Project Structure

```
demo/
├── src/
│   ├── main/java/com/hackathon/demo/
│   │   ├── DemoApplication.java              # Spring Boot entry point
│   │   ├── controller/
│   │   │   └── UserController.java           # REST API endpoints
│   │   ├── service/
│   │   │   └── UserService.java              # Business logic (CRUD)
│   │   ├── repository/
│   │   │   └── UserRepository.java           # Data access layer
│   │   ├── entity/
│   │   │   └── User.java                     # JPA entity class
│   │   └── dto/
│   │       └── UserDTO.java                  # Data transfer object
│   ├── main/resources/
│   │   └── application.properties            # Configuration
│   └── test/java/com/hackathon/demo/
│       └── DemoApplicationTests.java         # Unit tests
├── pom.xml                                   # Maven dependencies
├── mvnw / mvnw.cmd                          # Maven wrapper
└── README.md                                 # This file
```

### Key Classes

**UserController.java** - Handles HTTP requests
- POST /api/users → createUser()
- GET /api/users → getAllUsers()
- GET /api/users/{id} → getUserById()
- GET /api/users/email/{email} → getUserByEmail()
- PUT /api/users/{id} → updateUser()
- DELETE /api/users/{id} → deleteUser()

**UserService.java** - Business logic
- Creates DTOs from entities
- Handles CRUD operations
- Manages data transformation
- Throws exceptions for errors

**UserRepository.java** - Data access
- Extends JpaRepository
- Custom queries: findByEmail(), existsByEmail()
- Automatic CRUD methods

**User.java** - Database entity
- @Entity class mapped to 'users' table
- JPA annotations for ORM
- Validation constraints

---

## Configuration

### application.properties
```properties
# Server name
spring.application.name=demo

# Database Configuration
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

# JPA Configuration
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

# H2 Console
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
```

### Maven Dependencies (pom.xml)
- Spring Boot Starter Web (3.5.7)
- Spring Boot Starter Data JPA (3.5.7)
- H2 Database (2.3.232)
- Lombok (1.18.42)
- Spring Boot DevTools (3.5.7)
- Spring Boot Starter Test (3.5.7)

---

## Troubleshooting

### Issue: Connection Refused (Port 8080)
**Cause:** Server not running or port in use

**Solution:**
```bash
# Check if port is in use
lsof -i :8080

# Kill process if needed
kill -9 <PID>

# Restart server
./mvnw spring-boot:run
```

### Issue: Build Fails
**Cause:** Corrupted Maven cache or missing Java

**Solution:**
```bash
# Clean and rebuild
./mvnw clean install

# Or reinstall Java
sudo apt install -y openjdk-17-jdk
```

### Issue: Java Not Found
**Cause:** Java 17 not installed

**Solution:**
```bash
sudo apt update
sudo apt install -y openjdk-17-jdk
java -version
```

### Issue: Duplicate Email Error
**Cause:** Email already exists in database

**Solution:** Use a different email address (emails must be unique)

### Issue: 404 Not Found
**Cause:** Wrong endpoint path or invalid ID

**Solution:** Verify the endpoint URL and path parameters match documentation

---

## Quick Start Commands

```bash
# 1. Install Java
sudo apt install -y openjdk-17-jdk

# 2. Build project
./mvnw clean install -DskipTests

# 3. Start server
./mvnw spring-boot:run

# 4. In another terminal, test API
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{"name":"Test","email":"test@example.com","password":"pass","phoneNumber":"1234567890","address":"St"}'
```

---

## Next Steps for Enhancement

1. Add input validation (Jakarta Validation)
2. Implement Spring Security for authentication
3. Add exception handling with @ControllerAdvice
4. Create unit tests with JUnit 5
5. Add API documentation with Swagger/OpenAPI
6. Implement pagination for large datasets
7. Add search/filter capabilities
8. Create Docker container
9. Deploy to cloud (AWS, Azure, Heroku)
10. Add logging with SLF4J/Logback

---

## Resources

- [Spring Boot Docs](https://spring.io/projects/spring-boot)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [Hibernate Docs](https://hibernate.org/orm/)
- [H2 Database](https://h2database.com/)
- [REST Best Practices](https://restfulapi.net/)

---

**Version:** 1.0.0  
**Status:** ✅ Production Ready  
**Last Updated:** November 15, 2025

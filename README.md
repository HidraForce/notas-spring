# Notes API

A RESTful Notes API built with Spring Boot, PostgreSQL, Spring Security, and JWT Authentication.

## Features

* User registration
* User authentication using JWT
* Password encryption using BCrypt
* Create notes
* List user notes
* Update notes
* Delete notes
* Update profile information
* Ownership validation for notes
* Global exception handling
* PostgreSQL persistence with Spring Data JPA

## Tech Stack

* Java 17
* Spring Boot 4
* Spring Security
* Spring Data JPA
* PostgreSQL
* JWT (JSON Web Token)
* Gradle

---

# Setup

## Clone Repository

```bash
git clone https://github.com/yourusername/notas-api.git
cd notas-api
```

## Configure Database

Create a PostgreSQL database:

```sql
CREATE DATABASE notasdb;
```

Configure:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/notasdb
spring.datasource.username=your_username
spring.datasource.password=your_password

jwt.secret=your_secret_key
```

## Run Application

```bash
./gradlew bootRun
```

Application will start at:

```text
http://localhost:8080
```

---

# Authentication

The API uses JWT Authentication.

After login, use the returned token in the Authorization header:

```http
Authorization: Bearer YOUR_TOKEN
```

---

# Endpoints

## Register User

### POST /users

Request:

```json
{
  "username": "john",
  "email": "john@example.com",
  "password": "123456"
}
```

Response:

```json
{
  "id": 1,
  "username": "john",
  "email": "john@example.com",
  "role": "USER"
}
```

---

## Login

### POST /auth/login

Request:

```json
{
  "email": "john@example.com",
  "password": "123456"
}
```

Response:

```json
{
  "token": "jwt_token_here"
}
```

---

# Notes

All note endpoints require authentication.

## Create Note

### POST /notes

Request:

```json
{
  "title": "My First Note",
  "content": "Hello World"
}
```

---

## Get My Notes

### GET /notes/user

Response:

```json
[
  {
    "id": 1,
    "title": "My First Note",
    "content": "Hello World"
  }
]
```

---

## Update Note

### PUT /notes/{id}

Request:

```json
{
  "title": "Updated Title",
  "content": "Updated Content"
}
```

---

## Delete Note

### DELETE /notes/{id}

Deletes a note only if it belongs to the authenticated user.

---

# User Profile

## Update Profile

### PUT /users/me

Request:

```json
{
  "username": "new_username",
  "email": "new_email@example.com",
  "password": "new_password"
}
```

---

# Security

* BCrypt password hashing
* Stateless authentication
* JWT tokens
* User ownership validation
* Protected endpoints
* Global exception handling

---

# Future Improvements

* Refresh Tokens
* Role-based authorization (ADMIN / USER)
* Swagger/OpenAPI Documentation
* Docker Compose
* Pagination
* Unit Tests
* Integration Tests

---

# Author

Bruno Rodrigues Galão Vieira

Backend Developer focused on Java, Spring Boot, Go, REST APIs, PostgreSQL, Docker, and Software Engineering.

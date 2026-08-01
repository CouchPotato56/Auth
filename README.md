# Auth

A Spring Boot authentication example with Swagger/OpenAPI documentation.

## Overview

This repository contains a simple Spring Boot REST API for authentication.
It includes a minimal login controller, DTO models, and in-memory auth logic for demonstration.

## Project Structure

```text
src/main/java/com/example/auth/
  AuthApplication.java
  AuthService.java
  Main.java
  User.java
  config/
    OpenApiConfig.java
  controller/
    AuthController.java
  model/
    AuthResponse.java
    LoginRequest.java
    TokenValidationRequest.java
    TokenValidationResponse.java
src/test/java/com/example/auth/
  AuthControllerTest.java
pom.xml
```

## Requirements

- Java 21
- Maven

## How to Run

From the project root, start the application with Maven:

```bash
mvn spring-boot:run
```

Or build and run the jar:

```bash
mvn package
java -jar target/auth-1.0.0.jar
```

## API

POST `/api/auth/login`

Request body example:

```json
{
  "username": "admin",
  "password": "password"
}
```

Response example:

```
<generated-jwt-token>
```

On invalid credentials, the endpoint returns `401 Unauthorized`.

POST `/api/auth/validate-token`

Request body example:

```json
{
  "token": "<generated-jwt-token>"
}
```

Response example:

```json
{
  "valid": true,
  "username": "admin"
}
```

## Swagger / OpenAPI

Once the app is running, view API docs at:

- http://localhost:8080/swagger-ui.html
- http://localhost:8080/v3/api-docs

## Notes

- This is a demo project and not intended for production use.
- Authentication is in-memory and passwords are not hashed.

# Quick Reference Guide

## API Endpoints

### Login Endpoint

```
GET /login/login
```

**Parameters:**
- `user` (required): Username
- `pwd` (required): Password

**Example:**
```bash
curl "http://localhost:8080/login/login?user=john&pwd=secret"
```

**Response:**
```
johnlogin succeed.
```

## Component Reference

### Classes

| Class | Package | Description |
|-------|---------|-------------|
| `ElkDemoApplication` | `com.lzhi.elkdemo` | Main Spring Boot application |
| `LoginController` | `com.lzhi.elkdemo.application.controller` | REST controller for login |

### Public Methods

#### ElkDemoApplication
- `main(String[] args)` - Application entry point

#### LoginController
- `login(String user, String pwd)` - GET `/login/login` - Processes login request

## Common Commands

```bash
# Build
./mvnw clean package

# Run
./mvnw spring-boot:run

# Test
./mvnw test

# Run JAR
java -jar target/elkdemo-0.0.1-SNAPSHOT.jar
```

## Configuration

### Default Port
- 8080 (configurable via `application.properties`)

### Logging
- Console: Enabled
- File: Disabled
- Logstash: Disabled (configured but not active)

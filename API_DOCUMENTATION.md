# ELK Demo Application - API Documentation

## Table of Contents
1. [Overview](#overview)
2. [Getting Started](#getting-started)
3. [API Endpoints](#api-endpoints)
4. [Components](#components)
5. [Configuration](#configuration)
6. [Examples](#examples)
7. [Testing](#testing)

---

## Overview

The ELK Demo Application is a Spring Boot-based REST API application designed to demonstrate integration with the ELK (Elasticsearch, Logstash, Kibana) stack for centralized logging. The application provides authentication endpoints and structured logging capabilities.

### Technology Stack
- **Framework**: Spring Boot 2.4.2
- **Java Version**: 1.8
- **Build Tool**: Maven
- **Cloud**: Spring Cloud 2020.0.0
- **Logging**: Logback with Logstash integration
- **Libraries**: Lombok, Spring Web

### Project Structure
```
com.lzhi.elkdemo/
├── ElkDemoApplication.java          # Main application entry point
└── application/
    └── controller/
        └── LoginController.java      # REST API controller
```

---

## Getting Started

### Prerequisites
- Java 8 or higher
- Maven 3.6+
- (Optional) ELK Stack setup for log aggregation

### Building the Application

```bash
# Clone the repository
git clone <repository-url>
cd elkdemo

# Build the project
./mvnw clean package

# Run the application
./mvnw spring-boot:run
```

Or using the packaged JAR:
```bash
java -jar target/elkdemo-0.0.1-SNAPSHOT.jar
```

### Default Configuration
- The application runs on the default Spring Boot port (typically 8080)
- Logging is configured to output to console and optionally to Logstash

---

## API Endpoints

### Base URL
All API endpoints are prefixed with `/login` base path.

---

### 1. User Login

Authenticates a user with provided credentials.

**Endpoint**: `GET /login/login`

**Description**: Validates user credentials and returns a login success message.

#### Request Parameters

| Parameter | Type   | Required | Description                    |
|-----------|--------|----------|--------------------------------|
| `user`    | String | Yes      | Username for authentication    |
| `pwd`     | String | Yes      | Password for authentication    |

#### Request Example

```bash
# Using cURL
curl -X GET "http://localhost:8080/login/login?user=john.doe&pwd=secret123"

# Using HTTP
GET http://localhost:8080/login/login?user=john.doe&pwd=secret123
```

#### Response

**Success Response** (200 OK)
- **Content-Type**: `text/plain;charset=UTF-8`
- **Body**: `{username>login succeed.`

**Example Response**:
```
john.doelogin succeed.
```

**Note**: The current implementation concatenates the username with "login succeed." without proper formatting. This is a known limitation.

#### Response Codes

| Code | Description                    |
|------|--------------------------------|
| 200  | Success - Login processed      |
| 400  | Bad Request - Missing params  |

#### Error Handling

If required parameters are missing:
```json
{
  "timestamp": "2024-01-15T10:30:00.000+00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Required request parameter 'user' for method parameter type String is not present",
  "path": "/login/login"
}
```

---

## Components

### 1. ElkDemoApplication

**Package**: `com.lzhi.elkdemo`

**Class**: `ElkDemoApplication`

**Description**: Main Spring Boot application class that serves as the entry point for the application.

**Annotations**:
- `@SpringBootApplication`: Enables auto-configuration, component scanning, and configuration properties

**Public Methods**:

#### `main(String[] args)`
- **Type**: `public static void`
- **Parameters**: 
  - `args` (String[]): Command-line arguments
- **Description**: Application entry point that initializes and runs the Spring Boot application
- **Returns**: `void`
- **Usage**:
  ```java
  public static void main(String[] args) {
      SpringApplication.run(ElkDemoApplication.class, args);
  }
  ```

**Example Usage**:
```bash
# Run with custom arguments
java -jar elkdemo-0.0.1-SNAPSHOT.jar --server.port=9090
```

---

### 2. LoginController

**Package**: `com.lzhi.elkdemo.application.controller`

**Class**: `LoginController`

**Description**: REST controller that handles authentication-related HTTP requests. Uses SLF4J for logging.

**Annotations**:
- `@RestController`: Marks the class as a REST controller, combining `@Controller` and `@ResponseBody`
- `@RequestMapping("/login")`: Maps all methods in this controller to the `/login` base path
- `@Slf4j`: Lombok annotation that generates a logger field named `log`

**Public Methods**:

#### `login(String user, String pwd)`
- **Type**: `public String`
- **HTTP Method**: `GET`
- **Path**: `/login/login` (full path: `/login/login`)
- **Parameters**:
  - `user` (String, required): Username parameter from query string
  - `pwd` (String, required): Password parameter from query string
- **Description**: Processes user login request and returns a success message
- **Returns**: `String` - Login success message in format: `{username}login succeed.`
- **Request Mapping**: `@GetMapping("/login")`
- **Request Parameters**: 
  - `@RequestParam("user") String user`
  - `@RequestParam("pwd") String pwd`

**Method Signature**:
```java
@GetMapping("/login")
public String login(@RequestParam("user") String user,
                    @RequestParam("pwd") String pwd) {
    return user + "login succeed.";
}
```

**Logging**: The controller has access to a `log` field (via `@Slf4j`) for structured logging, though it's not currently used in the implementation.

**Example Usage**:
```java
// The method is automatically called when a GET request is made to /login/login
// No direct Java code invocation needed - handled by Spring MVC
```

---

## Configuration

### Application Properties

The `application.properties` file is currently empty. You can configure the following:

```properties
# Server Configuration
server.port=8080
server.servlet.context-path=/

# Application Configuration
spring.application.name=elkdemo

# Logging Configuration
logging.level.com.lzhi.elkdemo=INFO
logging.level.root=INFO
```

### Logback Configuration

The application uses Logback for logging with ELK stack integration. Configuration is in `src/main/resources/logback.txt`.

#### Key Features:
1. **Console Appender**: Outputs logs to console with formatted pattern
2. **File Appender**: (Currently disabled) Writes logs to files with daily rotation
3. **Logstash Appender**: (Currently disabled) Sends logs to Logstash at `127.0.0.1:5044`

#### Log Format:
- **Console**: `%d{yyyy-MM-dd HH:mm:ss.SSS} [%thread] %-5level %logger{50} - %msg%n`
- **Logstash JSON**: Custom JSON format with app name, level, thread, class, and message

#### Enabling Logstash Integration:

To enable Logstash logging, uncomment the following in `logback.txt`:
```xml
<appender-ref ref="stash" />
```

Ensure Logstash is running and configured to receive logs on port 5044.

---

## Examples

### Example 1: Basic Login Request

**Request**:
```bash
curl -X GET "http://localhost:8080/login/login?user=alice&pwd=mypassword"
```

**Response**:
```
alicelogin succeed.
```

### Example 2: Login with Special Characters

**Request**:
```bash
curl -X GET "http://localhost:8080/login/login?user=user%40example.com&pwd=pass%23123"
```

**Response**:
```
user@example.comlogin succeed.
```

### Example 3: Using Postman

1. **Method**: GET
2. **URL**: `http://localhost:8080/login/login`
3. **Params**:
   - `user`: `testuser`
   - `pwd`: `testpass`
4. **Send** → Response: `testuserlogin succeed.`

### Example 4: Using JavaScript (Fetch API)

```javascript
async function login(user, password) {
    const url = `http://localhost:8080/login/login?user=${encodeURIComponent(user)}&pwd=${encodeURIComponent(password)}`;
    
    try {
        const response = await fetch(url, {
            method: 'GET',
            headers: {
                'Accept': 'text/plain'
            }
        });
        
        if (response.ok) {
            const result = await response.text();
            console.log('Login result:', result);
            return result;
        } else {
            console.error('Login failed:', response.status);
        }
    } catch (error) {
        console.error('Error:', error);
    }
}

// Usage
login('john.doe', 'secret123');
```

### Example 5: Using Java (RestTemplate)

```java
import org.springframework.web.client.RestTemplate;
import java.net.URI;
import java.net.URISyntaxException;

public class LoginClient {
    private static final String BASE_URL = "http://localhost:8080";
    private RestTemplate restTemplate = new RestTemplate();
    
    public String login(String user, String password) throws URISyntaxException {
        String url = BASE_URL + "/login/login?user=" + user + "&pwd=" + password;
        return restTemplate.getForObject(new URI(url), String.class);
    }
    
    public static void main(String[] args) throws URISyntaxException {
        LoginClient client = new LoginClient();
        String result = client.login("testuser", "testpass");
        System.out.println(result); // Output: testuserlogin succeed.
    }
}
```

### Example 6: Using Python (requests)

```python
import requests

def login(user, password):
    url = "http://localhost:8080/login/login"
    params = {
        "user": user,
        "pwd": password
    }
    
    response = requests.get(url, params=params)
    
    if response.status_code == 200:
        return response.text
    else:
        return f"Error: {response.status_code}"

# Usage
result = login("john.doe", "secret123")
print(result)  # Output: john.doelogin succeed.
```

---

## Testing

### Unit Testing

The project includes a basic test class: `ElkDemoApplicationTests`

**Location**: `src/test/java/com/lzhi/elkdemo/ElkDemoApplicationTests.java`

**Test Method**: `contextLoads()`
- Verifies that the Spring application context loads successfully
- Ensures all beans are properly configured

**Running Tests**:
```bash
# Run all tests
./mvnw test

# Run specific test class
./mvnw test -Dtest=ElkDemoApplicationTests
```

### Integration Testing Example

You can create integration tests for the LoginController:

```java
package com.lzhi.elkdemo.application.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(LoginController.class)
class LoginControllerTest {
    
    @Autowired
    private MockMvc mockMvc;
    
    @Test
    void testLogin() throws Exception {
        mockMvc.perform(get("/login/login")
                .param("user", "testuser")
                .param("pwd", "testpass"))
                .andExpect(status().isOk())
                .andExpect(content().string("testuserlogin succeed."));
    }
    
    @Test
    void testLoginMissingParams() throws Exception {
        mockMvc.perform(get("/login/login"))
                .andExpect(status().isBadRequest());
    }
}
```

### Manual Testing

1. **Start the application**:
   ```bash
   ./mvnw spring-boot:run
   ```

2. **Test the endpoint**:
   ```bash
   curl "http://localhost:8080/login/login?user=test&pwd=test"
   ```

3. **Verify logs**: Check console output for application logs

---

## Best Practices

### Security Considerations

⚠️ **Important Security Notes**:

1. **Password in URL**: The current implementation passes passwords as query parameters, which is **not secure**:
   - Passwords appear in server logs
   - Passwords appear in browser history
   - Passwords can be intercepted in network traffic
   - **Recommendation**: Use POST requests with request body for sensitive data

2. **No Authentication**: The endpoint doesn't actually validate credentials
   - **Recommendation**: Implement proper authentication mechanism (JWT, OAuth2, etc.)

3. **No Input Validation**: No validation on user input
   - **Recommendation**: Add input validation and sanitization

### Recommended Improvements

1. **Use POST for Login**:
   ```java
   @PostMapping("/login")
   public ResponseEntity<?> login(@RequestBody LoginRequest request) {
       // Implementation
   }
   ```

2. **Add Request/Response DTOs**:
   ```java
   public class LoginRequest {
       private String username;
       private String password;
       // getters, setters
   }
   
   public class LoginResponse {
       private String message;
       private String token; // JWT token
       // getters, setters
   }
   ```

3. **Add Input Validation**:
   ```java
   @PostMapping("/login")
   public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {
       // Implementation
   }
   ```

4. **Add Logging**:
   ```java
   @GetMapping("/login")
   public String login(@RequestParam("user") String user,
                       @RequestParam("pwd") String pwd) {
       log.info("Login attempt for user: {}", user);
       // Implementation
       log.info("Login successful for user: {}", user);
       return user + "login succeed.";
   }
   ```

---

## Troubleshooting

### Common Issues

1. **Port Already in Use**:
   ```
   Error: Port 8080 is already in use
   ```
   **Solution**: Change port in `application.properties`:
   ```properties
   server.port=8081
   ```

2. **Missing Parameters**:
   ```
   Required request parameter 'user' for method parameter type String is not present
   ```
   **Solution**: Ensure both `user` and `pwd` parameters are provided in the request

3. **Logstash Connection Failed**:
   ```
   Failed to connect to Logstash at 127.0.0.1:5044
   ```
   **Solution**: 
   - Ensure Logstash is running
   - Verify the port in `logback.txt`
   - Check firewall settings

---

## Additional Resources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Web MVC Documentation](https://docs.spring.io/spring-framework/docs/current/reference/html/web.html)
- [ELK Stack Documentation](https://www.elastic.co/guide/index.html)
- [Logback Documentation](http://logback.qos.ch/documentation.html)

---

## Version Information

- **Application Version**: 0.0.1-SNAPSHOT
- **Spring Boot Version**: 2.4.2
- **Spring Cloud Version**: 2020.0.0
- **Java Version**: 1.8

---

## License

[Specify your license here]

---

## Support

For issues, questions, or contributions, please contact the development team or open an issue in the project repository.

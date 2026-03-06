# Spring Boot WebFlux Tutorial

A comprehensive tutorial project for learning Spring Boot WebFlux - the reactive web framework.

## 📁 Project Structure

```
springboot-webflux-tutorial/
├── src/main/java/com/tutorial/webflux/
│   ├── WebfluxTutorialApplication.java    # Main Application
│   ├── config/
│   │   ├── MongoConfig.java               # MongoDB configuration
│   │   └── WebFluxConfig.java             # CORS configuration
│   ├── controller/
│   │   └── UserController.java            # REST endpoints
│   ├── dto/
│   │   └── UserDto.java                   # Data Transfer Object
│   ├── exception/
│   │   ├── ResourceNotFoundException.java
│   │   ├── DuplicateResourceException.java
│   │   ├── ErrorResponse.java
│   │   └── GlobalExceptionHandler.java    # Global error handling
│   ├── model/
│   │   └── User.java                      # Entity
│   ├── repository/
│   │   └── UserRepository.java            # Data access layer
│   └── service/
│       ├── UserService.java               # Service interface
│       └── impl/
│           └── UserServiceImpl.java       # Service implementation
├── src/main/resources/
│   └── application.properties             # Configuration
├── src/test/java/
│   └── WebfluxTutorialApplicationTests.java  # Comprehensive tests
└── pom.xml
```

## 🛠️ Technologies Used

| Technology | Description |
|------------|-------------|
| Spring Boot 3.2.3 | Framework |
| Spring WebFlux | Reactive Web |
| Spring Data MongoDB Reactive | Reactive Database |
| Project Reactor | Reactive Streams |
| Lombok | Reduce Boilerplate |
| Java 21 | Language |

## 🚀 Quick Start

### Prerequisites
- Java 21+
- Maven 3.6+
- MongoDB running on localhost:27017

### Start MongoDB with Docker
```bash
docker run -d --name mongodb -p 27017:27017 mongo
```

### Run the Application
```bash
cd springboot-webflux-tutorial
mvn spring-boot:run
```

The application will start on **http://localhost:8080**

## 📡 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/users` | Create a new user |
| GET | `/api/users` | Get all users |
| GET | `/api/users/{id}` | Get user by ID |
| GET | `/api/users/email/{email}` | Get user by email |
| GET | `/api/users/active` | Get all active users |
| GET | `/api/users/search?name=` | Search users by name |
| PUT | `/api/users/{id}` | Update user |
| DELETE | `/api/users/{id}` | Delete user |
| PATCH | `/api/users/{id}/activate` | Activate user |
| PATCH | `/api/users/{id}/deactivate` | Deactivate user |

## 📝 Example Requests

### Create User
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.doe@example.com",
    "phone": "1234567890"
  }'
```

### Get All Users
```bash
curl http://localhost:8080/api/users
```

### Search Users
```bash
curl "http://localhost:8080/api/users/search?name=john"
```

## 🔄 Reactive Concepts

### Mono vs Flux

| Type | Description | Use Case |
|------|-------------|----------|
| `Mono<T>` | 0 or 1 element | Single result (findById) |
| `Flux<T>` | 0 to N elements | Multiple results (findAll) |

### Key Operators

```java
// Mono operators
Mono.just("value")           // Create with value
Mono.empty()                 // Empty Mono
Mono.error(exception)        // Error Mono
mono.map(fn)                 // Transform
mono.flatMap(fn)             // Async transform
mono.switchIfEmpty(fallback) // Fallback if empty

// Flux operators
Flux.just("a", "b", "c")     // Create with values
Flux.fromIterable(list)      // Create from collection
flux.filter(predicate)       // Filter elements
flux.take(n)                 // Take first n
flux.skip(n)                 // Skip first n
Flux.merge(flux1, flux2)     // Merge streams
Flux.concat(flux1, flux2)    // Concatenate streams
```

## 🧪 Running Tests

```bash
mvn test
```

## 📊 Health Check

```bash
curl http://localhost:8080/actuator/health
```

## 📚 Learning Resources

- [Spring WebFlux Documentation](https://docs.spring.io/spring-framework/reference/web/webflux.html)
- [Project Reactor](https://projectreactor.io/)
- [Reactive Streams](https://www.reactive-streams.org/)
